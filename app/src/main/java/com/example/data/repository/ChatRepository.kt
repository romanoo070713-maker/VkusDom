package com.example.data.repository

import android.content.Context
import android.util.Base64
import android.util.Log
import com.example.R
import com.example.data.model.ChatDirectoryEntry
import com.example.data.model.ChatMessage
import com.example.data.model.ChatMessageType
import com.example.data.model.ChatProfile
import com.example.data.model.ChatRoom
import com.example.data.model.MediaChunk
import com.example.data.model.TagClaim
import com.example.data.model.TagLookupResult
import com.example.data.remote.OperationType
import com.example.data.remote.handleFirestoreError
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import java.io.File
import java.security.MessageDigest
import java.util.Locale
import java.util.UUID

class ChatRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        db = FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String =
        auth.currentUser?.uid ?: throw IllegalStateException("Требуется вход через Google.")

    fun isCurrentUserAdmin(): Boolean {
        val user = auth.currentUser ?: return false
        return user.email.equals(ADMIN_EMAIL, ignoreCase = true) && user.isEmailVerified
    }

    suspend fun claimAdminWithKey(secretKey: String): Result<Unit> {
        val uid = requireUserId()
        val user = auth.currentUser ?: return Result.failure(IllegalStateException("Требуется вход через Google"))
        val cleanKey = secretKey.trim()
        require(cleanKey == "VKUSDOMA-ADMIN-SECRET-0707") { "Неверный секретный ключ администратора" }

        return try {
            val adminRef = db.collection("admins").document(uid)
            adminRef.set(
                mapOf(
                    "uid" to uid,
                    "email" to (user.email ?: ""),
                    "secretKey" to cleanKey,
                    "grantedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, "admins/$uid")
            Result.failure(e)
        }
    }

    private fun chatsCollection() = db.collection("chats")
    private fun invitesCollection() = db.collection("chatInvites")
    private fun profilesCollection() = db.collection("chatProfiles")
    private fun directoryCollection() = db.collection("chatDirectory")
    private fun tagClaimsCollection() = db.collection("tagClaims")

    fun observeMyProfile(userId: String): Flow<ChatProfile?> = flow {
        val path = "chatProfiles/$userId"
        emitAll(
            profilesCollection()
                .document(userId)
                .snapshots()
                .map { snap ->
                    if (!snap.exists()) null
                    else snap.toObject(
                        ChatProfile::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.GET, path)
                    }
                    throw error
                }
        )
    }

    fun observeChatRooms(userId: String): Flow<List<ChatRoom>> = flow {
        val path = "chats"
        emitAll(
            chatsCollection()
                .whereArrayContains("memberUids", userId)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        ChatRoom::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.updatedAt?.toDate()?.time ?: 0L }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeMessages(chatId: String, userId: String): Flow<List<ChatMessage>> = flow {
        val path = "chats/$chatId/messages"
        emitAll(
            chatsCollection()
                .document(chatId)
                .collection("messages")
                .whereArrayContains("memberUids", userId)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        ChatMessage::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedBy { it.createdAt?.toDate()?.time ?: Long.MAX_VALUE }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun ensureProfileInitialized(
        userId: String,
        displayName: String,
        starterRoomTitle: String
    ): Result<ChatProfile> {
        val path = "chatProfiles/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "User mismatch" }
            val cleanName = displayName.trim().ifBlank { "Шеф" }.take(60)
            val initial = cleanName.firstOrNull()?.uppercase()?.take(2) ?: "Ш"
            val inviteCode = deriveUserCode(uid)
            val isAdminUser = isCurrentUserAdmin()

            val profileRef = profilesCollection().document(uid)
            val dirRef = directoryCollection().document(inviteCode)
            val profileSnap = profileRef.get().await()
            val dirSnap = dirRef.get().await()

            val batch = db.batch()
            var hasBatchWrites = false

            if (!profileSnap.exists()) {
                batch.set(
                    profileRef,
                    mapOf(
                        "userId" to uid,
                        "displayName" to cleanName,
                        "avatarInitial" to initial,
                        "handle" to "",
                        "inviteCode" to inviteCode,
                        "subscribed" to isAdminUser,
                        "nickColorHex" to "",
                        "badgeKey" to "",
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                hasBatchWrites = true
            } else {
                // Migrate legacy profile docs safely if missing new subscription/handle fields
                val missingFields = !profileSnap.contains("subscribed") ||
                    !profileSnap.contains("handle") ||
                    !profileSnap.contains("nickColorHex") ||
                    !profileSnap.contains("badgeKey")
                if (missingFields) {
                    batch.update(
                        profileRef,
                        mapOf(
                            "handle" to (profileSnap.getString("handle") ?: ""),
                            "subscribed" to (profileSnap.getBoolean("subscribed") ?: false),
                            "nickColorHex" to (profileSnap.getString("nickColorHex") ?: ""),
                            "badgeKey" to (profileSnap.getString("badgeKey") ?: ""),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                    hasBatchWrites = true
                }
                if (isAdminUser && profileSnap.getBoolean("subscribed") != true) {
                    // Admin can self-activate subscription via Action 2
                    if (!hasBatchWrites) {
                        profileRef.update(
                            mapOf(
                                "subscribed" to true,
                                "updatedAt" to FieldValue.serverTimestamp()
                            )
                        ).await()
                    }
                }
            }

            if (!dirSnap.exists()) {
                batch.set(
                    dirRef,
                    mapOf(
                        "userId" to uid,
                        "displayName" to cleanName,
                        "avatarInitial" to initial,
                        "inviteCode" to inviteCode,
                        "handle" to (profileSnap.getString("handle") ?: ""),
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                hasBatchWrites = true
            } else if (!dirSnap.contains("handle")) {
                batch.update(
                    dirRef,
                    mapOf(
                        "handle" to (profileSnap.getString("handle") ?: ""),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                hasBatchWrites = true
            }

            if (hasBatchWrites) {
                batch.commit().await()
            }

            // Ensure admin always has subscribed = true even if migrated above
            if (isAdminUser) {
                val refreshed = profileRef.get().await()
                if (refreshed.getBoolean("subscribed") != true) {
                    profileRef.update(
                        mapOf(
                            "subscribed" to true,
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    ).await()
                }
            }

            val finalProfile = profileRef.get().await().toObject(
                ChatProfile::class.java,
                DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
            ) ?: ChatProfile(
                userId = uid,
                displayName = cleanName,
                avatarInitial = initial,
                inviteCode = inviteCode,
                subscribed = isAdminUser
            )

            if (isAdminUser || finalProfile.subscribed) {
                ensureStarterRoomIfSubscribed(uid, starterRoomTitle)
            }

            Result.success(finalProfile)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun ensureStarterRoomIfSubscribed(
        userId: String,
        starterRoomTitle: String
    ) {
        try {
            val uid = requireUserId()
            check(uid == userId) { "User mismatch" }
            val existingRooms = chatsCollection()
                .whereArrayContains("memberUids", uid)
                .get()
                .await()
            if (!existingRooms.isEmpty) return

            val roomId = UUID.randomUUID().toString()
            val joinCode = generateRoomJoinCode()
            val cleanRoomTitle = starterRoomTitle.trim().ifBlank { "Моя кухня" }.take(80)

            val batch = db.batch()
            batch.set(
                chatsCollection().document(roomId),
                mapOf(
                    "title" to cleanRoomTitle,
                    "roomType" to "group",
                    "creatorId" to uid,
                    "joinCode" to joinCode,
                    "memberUids" to listOf(uid),
                    "lastMessageText" to "",
                    "lastMessageType" to "none",
                    "lastSenderName" to "",
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            )
            batch.set(
                invitesCollection().document(joinCode),
                mapOf(
                    "chatId" to roomId,
                    "title" to cleanRoomTitle,
                    "creatorId" to uid,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            )
            batch.commit().await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.w("ChatRepository", "Starter room creation skipped: ${e.message}")
        }
    }

    suspend fun claimUserHandle(
        userId: String,
        rawHandle: String,
        displayName: String
    ): Result<String> {
        val cleanHandle = normalizeHandle(rawHandle)
        val path = "tagClaims/$cleanHandle"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "User mismatch" }
            require(isValidHandleFormat(cleanHandle)) {
                "Тег должен содержать 3–24 символа: латинские буквы a-z, цифры 0-9 или _"
            }

            val cleanName = displayName.trim().ifBlank { "Шеф" }.take(60)
            val initial = cleanName.firstOrNull()?.uppercase()?.take(2) ?: "Ш"
            val inviteCode = deriveUserCode(uid)

            val tagRef = tagClaimsCollection().document(cleanHandle)
            val existingTag = tagRef.get().await()
            if (existingTag.exists() && existingTag.getString("userId") != uid) {
                return Result.failure(
                    IllegalStateException("Тег @$cleanHandle уже занят. Попробуйте другой.")
                )
            }

            val profileRef = profilesCollection().document(uid)
            val profileSnap = profileRef.get().await()
            val dirRef = directoryCollection().document(inviteCode)
            val dirSnap = dirRef.get().await()

            val batch = db.batch()
            if (!existingTag.exists()) {
                batch.set(
                    tagRef,
                    mapOf(
                        "userId" to uid,
                        "handle" to cleanHandle,
                        "displayName" to cleanName,
                        "avatarInitial" to initial,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
            }

            if (!profileSnap.exists()) {
                batch.set(
                    profileRef,
                    mapOf(
                        "userId" to uid,
                        "displayName" to cleanName,
                        "avatarInitial" to initial,
                        "handle" to cleanHandle,
                        "inviteCode" to inviteCode,
                        "subscribed" to isCurrentUserAdmin(),
                        "nickColorHex" to "",
                        "badgeKey" to "",
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
            } else {
                batch.update(
                    profileRef,
                    mapOf(
                        "displayName" to cleanName,
                        "avatarInitial" to initial,
                        "handle" to cleanHandle,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
            }

            if (!dirSnap.exists()) {
                batch.set(
                    dirRef,
                    mapOf(
                        "userId" to uid,
                        "displayName" to cleanName,
                        "avatarInitial" to initial,
                        "inviteCode" to inviteCode,
                        "handle" to cleanHandle,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
            } else {
                batch.update(
                    dirRef,
                    mapOf(
                        "displayName" to cleanName,
                        "avatarInitial" to initial,
                        "handle" to cleanHandle,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
            }

            batch.commit().await()
            Result.success(cleanHandle)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun updateSubscriptionPerks(
        userId: String,
        displayName: String,
        nickColorHex: String,
        badgeKey: String
    ): Result<Unit> {
        val path = "chatProfiles/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "User mismatch" }
            val cleanName = displayName.trim().ifBlank { "Шеф" }.take(60)
            val initial = cleanName.firstOrNull()?.uppercase()?.take(2) ?: "Ш"
            val cleanColor = nickColorHex.trim().take(12)
            val cleanBadge = badgeKey.trim().take(40)

            profilesCollection().document(uid).update(
                mapOf(
                    "displayName" to cleanName,
                    "avatarInitial" to initial,
                    "nickColorHex" to cleanColor,
                    "badgeKey" to cleanBadge,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun lookupUserByHandle(rawHandle: String): Result<TagLookupResult> {
        val cleanHandle = normalizeHandle(rawHandle)
        val path = "tagClaims/$cleanHandle"
        return try {
            requireUserId()
            require(isValidHandleFormat(cleanHandle)) {
                "Введите корректный @тег (3–24 латинских символа, цифр или _)"
            }
            val tagSnap = tagClaimsCollection().document(cleanHandle).get().await()
            if (!tagSnap.exists()) {
                return Result.failure(
                    IllegalArgumentException("Пользователь @$cleanHandle не найден")
                )
            }
            val claim = tagSnap.toObject(
                TagClaim::class.java,
                DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
            ) ?: throw IllegalStateException("Профиль тега повреждён")

            val subscribed = if (isCurrentUserAdmin()) {
                try {
                    profilesCollection().document(claim.userId).get().await()
                        .getBoolean("subscribed") ?: false
                } catch (_: Exception) {
                    null
                }
            } else {
                null
            }

            Result.success(
                TagLookupResult(
                    userId = claim.userId,
                    handle = claim.handle,
                    displayName = claim.displayName,
                    avatarInitial = claim.avatarInitial,
                    subscribed = subscribed
                )
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.GET, path)
            Result.failure(e)
        }
    }

    suspend fun adminSetSubscriptionByHandle(
        rawHandle: String,
        grant: Boolean
    ): Result<TagLookupResult> {
        val cleanHandle = normalizeHandle(rawHandle)
        val path = "tagClaims/$cleanHandle"
        return try {
            require(isCurrentUserAdmin()) { "Доступ только для администратора." }
            val lookup = lookupUserByHandle(cleanHandle).getOrThrow()

            profilesCollection().document(lookup.userId).update(
                mapOf(
                    "subscribed" to grant,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()

            Result.success(lookup.copy(subscribed = grant))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun createGroupRoom(
        userId: String,
        title: String,
        inviteHandles: List<String> = emptyList()
    ): Result<String> {
        val roomId = UUID.randomUUID().toString()
        val path = "chats/$roomId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "User mismatch" }
            val cleanTitle = title.trim().take(80)
            require(cleanTitle.isNotEmpty()) { "Введите название группы" }

            val resolvedUids = mutableListOf(uid)
            for (raw in inviteHandles) {
                val clean = normalizeHandle(raw)
                if (clean.isBlank()) continue
                require(isValidHandleFormat(clean)) {
                    "Некорректный тег: @$clean"
                }
                val snap = tagClaimsCollection().document(clean).get().await()
                if (!snap.exists()) {
                    throw IllegalArgumentException("Пользователь @$clean не найден")
                }
                val targetUid = snap.getString("userId").orEmpty()
                if (targetUid.isNotBlank() && targetUid !in resolvedUids) {
                    resolvedUids.add(targetUid)
                }
            }

            val joinCode = generateRoomJoinCode()
            val batch = db.batch()
            batch.set(
                chatsCollection().document(roomId),
                mapOf(
                    "title" to cleanTitle,
                    "roomType" to "group",
                    "creatorId" to uid,
                    "joinCode" to joinCode,
                    "memberUids" to resolvedUids.take(50),
                    "lastMessageText" to "",
                    "lastMessageType" to "none",
                    "lastSenderName" to "",
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            )
            batch.set(
                invitesCollection().document(joinCode),
                mapOf(
                    "chatId" to roomId,
                    "title" to cleanTitle,
                    "creatorId" to uid,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            )
            batch.commit().await()
            Result.success(roomId)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun addMemberToGroupByHandle(
        room: ChatRoom,
        rawHandle: String
    ): Result<TagLookupResult> {
        val path = "chats/${room.id}"
        return try {
            val uid = requireUserId()
            require(room.roomType == "group" && room.creatorId == uid) {
                "Добавлять участников по @тегу может создатель группы"
            }
            val lookup = lookupUserByHandle(rawHandle).getOrThrow()
            if (lookup.userId in room.memberUids) {
                return Result.failure(
                    IllegalStateException("@${lookup.handle} уже в этой группе")
                )
            }
            val updatedMembers = (room.memberUids + lookup.userId).distinct().take(50)
            chatsCollection().document(room.id).update(
                mapOf(
                    "title" to room.title,
                    "memberUids" to updatedMembers,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(lookup)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun removeMemberFromGroup(
        room: ChatRoom,
        targetUid: String
    ): Result<Unit> {
        val path = "chats/${room.id}"
        return try {
            val uid = requireUserId()
            require(room.roomType == "group" && room.creatorId == uid) {
                "Управлять участниками может создатель группы"
            }
            require(targetUid != uid) { "Нельзя удалить создателя группы" }
            val updatedMembers = room.memberUids.filter { it != targetUid }
            chatsCollection().document(room.id).update(
                mapOf(
                    "title" to room.title,
                    "memberUids" to updatedMembers,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun joinByCode(
        userId: String,
        rawInput: String,
        myDisplayName: String
    ): Result<String> {
        val trimmed = rawInput.trim()
        val upperCode = trimmed.uppercase().replace(" ", "")
        val normalizedTag = normalizeHandle(trimmed)
        return try {
            val uid = requireUserId()
            check(uid == userId) { "User mismatch" }
            require(trimmed.length in 3..32) {
                "Введите @тег или код"
            }

            // 1. If input starts with '@' or matches an existing @tag, start/open 1:1 DM by @tag
            if (trimmed.startsWith("@") || (isValidHandleFormat(normalizedTag) && !upperCode.startsWith("VK"))) {
                if (isValidHandleFormat(normalizedTag)) {
                    val tagSnap = tagClaimsCollection().document(normalizedTag).get().await()
                    if (tagSnap.exists()) {
                        val claim = tagSnap.toObject(
                            TagClaim::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        ) ?: throw IllegalStateException("Профиль пользователя не найден")
                        return openOrCreateDirectChat(
                            myUid = uid,
                            myDisplayName = myDisplayName,
                            peerUid = claim.userId,
                            peerDisplayName = "${claim.displayName} (@${claim.handle})"
                        )
                    } else if (trimmed.startsWith("@")) {
                        throw IllegalArgumentException("Тег @$normalizedTag не найден")
                    }
                }
            }

            require(upperCode.length in 4..24 && upperCode.matches(Regex("^[a-zA-Z0-9_\\-]+$"))) {
                "Некорректный код или @тег"
            }

            // 2. Check group room join code
            val inviteSnap = invitesCollection().document(upperCode).get().await()
            if (inviteSnap.exists()) {
                val chatId = inviteSnap.getString("chatId").orEmpty()
                require(chatId.isNotBlank()) { "Комната не найдена" }
                val chatRef = chatsCollection().document(chatId)
                val alreadyMember = try {
                    chatRef.get().await().exists()
                } catch (_: Exception) {
                    false
                }
                if (alreadyMember) {
                    return Result.success(chatId)
                }
                chatRef.update(
                    mapOf(
                        "memberUids" to FieldValue.arrayUnion(uid),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
                return Result.success(chatId)
            }

            // 3. Check user invite directory code (VK... 1:1 DM)
            val dirSnap = directoryCollection().document(upperCode).get().await()
            if (dirSnap.exists()) {
                val peer = dirSnap.toObject(
                    ChatDirectoryEntry::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                ) ?: throw IllegalStateException("Профиль пользователя не найден")
                val peerLabel = if (peer.handle.isNotBlank()) {
                    "${peer.displayName} (@${peer.handle})"
                } else {
                    peer.displayName
                }
                return openOrCreateDirectChat(
                    myUid = uid,
                    myDisplayName = myDisplayName,
                    peerUid = peer.userId,
                    peerDisplayName = peerLabel
                )
            }

            throw IllegalArgumentException("Код или @тег «$trimmed» не найден.")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, "chatInvites/$upperCode")
            Result.failure(e)
        }
    }

    private suspend fun openOrCreateDirectChat(
        myUid: String,
        myDisplayName: String,
        peerUid: String,
        peerDisplayName: String
    ): Result<String> {
        require(peerUid != myUid) { "Нельзя открыть диалог с самим собой" }
        val sortedUids = listOf(myUid, peerUid).sorted()
        val dmChatId = "dm_${sortedUids[0].take(20)}_${sortedUids[1].take(20)}"
        val dmRef = chatsCollection().document(dmChatId)
        val existingDm = try {
            dmRef.get().await().exists()
        } catch (_: Exception) {
            false
        }
        if (!existingDm) {
            val roomTitle = "$peerDisplayName & ${myDisplayName.trim().ifBlank { "Шеф" }}".take(80)
            dmRef.set(
                mapOf(
                    "title" to roomTitle,
                    "roomType" to "direct",
                    "creatorId" to myUid,
                    "joinCode" to generateRoomJoinCode(),
                    "memberUids" to sortedUids,
                    "lastMessageText" to "",
                    "lastMessageType" to "none",
                    "lastSenderName" to "",
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
        }
        return Result.success(dmChatId)
    }

    suspend fun sendTextMessage(
        room: ChatRoom,
        senderId: String,
        senderName: String,
        senderHandle: String,
        senderColorHex: String,
        senderBadgeKey: String,
        text: String
    ): Result<Unit> {
        val cleanText = text.trim().take(2000)
        if (cleanText.isEmpty()) return Result.success(Unit)
        return commitMessageInternal(
            room = room,
            senderId = senderId,
            senderName = senderName,
            senderHandle = senderHandle,
            senderColorHex = senderColorHex,
            senderBadgeKey = senderBadgeKey,
            type = ChatMessageType.TEXT,
            text = cleanText,
            previewText = cleanText.take(200),
            mediaMime = "",
            durationSec = 0,
            mediaBytes = null,
            waveform = emptyList(),
            recipeId = "",
            recipeTitle = ""
        )
    }

    suspend fun sendRecipeShareMessage(
        room: ChatRoom,
        senderId: String,
        senderName: String,
        senderHandle: String,
        senderColorHex: String,
        senderBadgeKey: String,
        recipeId: String,
        recipeTitle: String,
        caption: String = ""
    ): Result<Unit> {
        val cleanTitle = recipeTitle.trim().take(120)
        val preview = caption.trim().ifBlank { cleanTitle }.take(200)
        return commitMessageInternal(
            room = room,
            senderId = senderId,
            senderName = senderName,
            senderHandle = senderHandle,
            senderColorHex = senderColorHex,
            senderBadgeKey = senderBadgeKey,
            type = ChatMessageType.RECIPE,
            text = caption.trim().take(2000),
            previewText = preview,
            mediaMime = "",
            durationSec = 0,
            mediaBytes = null,
            waveform = emptyList(),
            recipeId = recipeId.take(128),
            recipeTitle = cleanTitle
        )
    }

    suspend fun sendVoiceMessage(
        context: Context,
        room: ChatRoom,
        senderId: String,
        senderName: String,
        senderHandle: String,
        senderColorHex: String,
        senderBadgeKey: String,
        audioFile: File,
        durationSec: Int,
        waveform: List<Int>
    ): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val bytes = audioFile.readBytes()
            val formattedSec = durationSec.coerceIn(1, 60)
            val res = commitMessageInternal(
                room = room,
                senderId = senderId,
                senderName = senderName,
                senderHandle = senderHandle,
                senderColorHex = senderColorHex,
                senderBadgeKey = senderBadgeKey,
                type = ChatMessageType.VOICE,
                text = "",
                previewText = "Голосовое · 0:${formattedSec.toString().padStart(2, '0')}",
                mediaMime = "audio/mp4",
                durationSec = formattedSec,
                mediaBytes = bytes,
                waveform = waveform.take(40),
                recipeId = "",
                recipeTitle = "",
                onGeneratedMessageId = { msgId ->
                    cacheBytesForMessage(context, msgId, "m4a", bytes)
                }
            )
            audioFile.delete()
            res
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            audioFile.delete()
            Result.failure(e)
        }
    }

    suspend fun sendVideoCircleMessage(
        context: Context,
        room: ChatRoom,
        senderId: String,
        senderName: String,
        senderHandle: String,
        senderColorHex: String,
        senderBadgeKey: String,
        videoFile: File,
        durationSec: Int
    ): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val bytes = videoFile.readBytes()
            val formattedSec = durationSec.coerceIn(1, 60)
            val res = commitMessageInternal(
                room = room,
                senderId = senderId,
                senderName = senderName,
                senderHandle = senderHandle,
                senderColorHex = senderColorHex,
                senderBadgeKey = senderBadgeKey,
                type = ChatMessageType.VIDEO_CIRCLE,
                text = "",
                previewText = "Видеокружок · 0:${formattedSec.toString().padStart(2, '0')}",
                mediaMime = "video/mp4",
                durationSec = formattedSec,
                mediaBytes = bytes,
                waveform = emptyList(),
                recipeId = "",
                recipeTitle = "",
                onGeneratedMessageId = { msgId ->
                    cacheBytesForMessage(context, msgId, "mp4", bytes)
                }
            )
            videoFile.delete()
            res
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            videoFile.delete()
            Result.failure(e)
        }
    }

    private suspend fun commitMessageInternal(
        room: ChatRoom,
        senderId: String,
        senderName: String,
        senderHandle: String,
        senderColorHex: String,
        senderBadgeKey: String,
        type: ChatMessageType,
        text: String,
        previewText: String,
        mediaMime: String,
        durationSec: Int,
        mediaBytes: ByteArray?,
        waveform: List<Int>,
        recipeId: String,
        recipeTitle: String,
        onGeneratedMessageId: ((String) -> Unit)? = null
    ): Result<Unit> {
        val chatRef = chatsCollection().document(room.id)
        val msgRef = chatRef.collection("messages").document()
        return try {
            val uid = requireUserId()
            check(uid == senderId) { "User mismatch" }
            val cleanSenderName = senderName.trim().ifBlank { "Шеф" }.take(60)
            val senderInitial = cleanSenderName.firstOrNull()?.uppercase()?.take(2) ?: "Ш"
            val members = room.memberUids.distinct().take(50).let {
                if (uid in it) it else (it + uid).take(50)
            }

            val base64String = if (mediaBytes != null && mediaBytes.isNotEmpty()) {
                Base64.encodeToString(mediaBytes, Base64.NO_WRAP)
            } else {
                ""
            }

            var inlinePayload = ""
            val chunkSlices = if (base64String.length <= MAX_INLINE_BASE64_CHARS) {
                inlinePayload = base64String
                emptyList()
            } else {
                val slices = base64String.chunked(MAX_CHUNK_BASE64_CHARS)
                require(slices.size <= MAX_CHUNKS) {
                    "Файл слишком большой для отправки (макс. 20 сек видеокружка)."
                }
                slices
            }

            onGeneratedMessageId?.invoke(msgRef.id)

            val batch = db.batch()
            batch.set(
                msgRef,
                mapOf(
                    "chatId" to room.id,
                    "senderId" to uid,
                    "senderName" to cleanSenderName,
                    "senderHandle" to senderHandle.trim().take(24),
                    "senderInitial" to senderInitial,
                    "senderColorHex" to senderColorHex.trim().take(12),
                    "senderBadgeKey" to senderBadgeKey.trim().take(40),
                    "memberUids" to members,
                    "type" to type.wireValue,
                    "text" to text.take(2000),
                    "mediaMime" to mediaMime.take(40),
                    "durationSec" to durationSec.coerceIn(0, 60),
                    "chunkCount" to chunkSlices.size,
                    "inlineMediaBase64" to inlinePayload,
                    "waveform" to waveform.take(40),
                    "recipeId" to recipeId.take(128),
                    "recipeTitle" to recipeTitle.take(120),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            )

            chunkSlices.forEachIndexed { index, slice ->
                val chunkRef = msgRef.collection("chunks").document("chunk_$index")
                batch.set(
                    chunkRef,
                    mapOf(
                        "chatId" to room.id,
                        "messageId" to msgRef.id,
                        "senderId" to uid,
                        "memberUids" to members,
                        "chunkIndex" to index,
                        "totalChunks" to chunkSlices.size,
                        "data" to slice,
                        "createdAt" to FieldValue.serverTimestamp()
                    )
                )
            }

            batch.update(
                chatRef,
                mapOf(
                    "lastMessageText" to previewText.take(200),
                    "lastMessageType" to type.wireValue,
                    "lastSenderName" to cleanSenderName,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            )
            batch.commit().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, msgRef.path)
            Result.failure(e)
        }
    }

    suspend fun resolveMediaFile(
        context: Context,
        message: ChatMessage,
        currentUserId: String
    ): File? = withContext(Dispatchers.IO) {
        val ext = if (message.messageType == ChatMessageType.VIDEO_CIRCLE) "mp4" else "m4a"
        val dir = File(context.cacheDir, "chat_media").apply { mkdirs() }
        val targetFile = File(dir, "${message.id}.$ext")
        if (targetFile.exists() && targetFile.length() > 128L) {
            return@withContext targetFile
        }

        val b64 = if (message.inlineMediaBase64.isNotBlank()) {
            message.inlineMediaBase64
        } else if (message.chunkCount > 0) {
            val snap = chatsCollection()
                .document(message.chatId)
                .collection("messages")
                .document(message.id)
                .collection("chunks")
                .whereArrayContains("memberUids", currentUserId)
                .get()
                .await()

            val chunks = snap.toObjects(
                MediaChunk::class.java,
                DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
            ).sortedBy { it.chunkIndex }

            if (chunks.isEmpty()) return@withContext null
            chunks.joinToString(separator = "") { it.data }
        } else {
            ""
        }

        if (b64.isBlank()) return@withContext null
        return@withContext try {
            val bytes = Base64.decode(b64, Base64.DEFAULT)
            val tmp = File(dir, "${message.id}.$ext.tmp")
            tmp.writeBytes(bytes)
            tmp.renameTo(targetFile)
            targetFile
        } catch (e: Exception) {
            Log.e("ChatRepository", "Failed to decode media for ${message.id}: ${e.message}")
            null
        }
    }

    private fun cacheBytesForMessage(context: Context, messageId: String, ext: String, bytes: ByteArray) {
        try {
            val dir = File(context.cacheDir, "chat_media").apply { mkdirs() }
            val target = File(dir, "$messageId.$ext")
            target.writeBytes(bytes)
        } catch (_: Exception) {
        }
    }

    private fun deriveUserCode(uid: String): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(uid.toByteArray())
        val chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"
        val sb = StringBuilder("VK")
        for (i in 0 until 6) {
            val idx = (digest[i].toInt() and 0xFF) % chars.length
            sb.append(chars[idx])
        }
        return sb.toString()
    }

    private fun generateRoomJoinCode(): String {
        val chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"
        val bytes = UUID.randomUUID().toString().toByteArray()
        val sb = StringBuilder()
        for (i in 0 until 6) {
            val idx = (bytes[i * 2].toInt() and 0xFF) % chars.length
            sb.append(chars[idx])
        }
        return sb.toString()
    }

    companion object {
        const val ADMIN_EMAIL = "roman.oo070713@gmail.com"
        private const val MAX_INLINE_BASE64_CHARS = 420_000
        private const val MAX_CHUNK_BASE64_CHARS = 420_000
        private const val MAX_CHUNKS = 30

        fun normalizeHandle(raw: String): String =
            raw.trim().removePrefix("@").lowercase(Locale.ROOT)
                .filter { it in 'a'..'z' || it in '0'..'9' || it == '_' }

        fun isValidHandleFormat(handle: String): Boolean =
            handle.matches(Regex("^[a-z0-9_]{3,24}$"))
    }
}
