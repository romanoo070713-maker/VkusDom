package com.example.data.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@Keep
@IgnoreExtraProperties
data class TagClaim(
    val userId: String = "",
    val handle: String = "",
    val displayName: String = "",
    val avatarInitial: String = "Ш",
    @ServerTimestamp
    val createdAt: Timestamp? = null,
    @ServerTimestamp
    val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class ChatProfile(
    val userId: String = "",
    val displayName: String = "",
    val avatarInitial: String = "Ш",
    val handle: String = "",
    val inviteCode: String = "",
    val subscribed: Boolean = false,
    val nickColorHex: String = "",
    val badgeKey: String = "",
    @ServerTimestamp
    val createdAt: Timestamp? = null,
    @ServerTimestamp
    val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class ChatDirectoryEntry(
    val userId: String = "",
    val displayName: String = "",
    val avatarInitial: String = "Ш",
    val inviteCode: String = "",
    val handle: String = "",
    @ServerTimestamp
    val createdAt: Timestamp? = null,
    @ServerTimestamp
    val updatedAt: Timestamp? = null
)

data class TagLookupResult(
    val userId: String,
    val handle: String,
    val displayName: String,
    val avatarInitial: String,
    val subscribed: Boolean? = null
)

@Keep
@IgnoreExtraProperties
data class ChatRoom(
    @DocumentId
    val id: String = "",
    val title: String = "",
    val roomType: String = "group",
    val creatorId: String = "",
    val joinCode: String = "",
    val memberUids: List<String> = emptyList(),
    val lastMessageText: String = "",
    val lastMessageType: String = "none",
    val lastSenderName: String = "",
    @ServerTimestamp
    val createdAt: Timestamp? = null,
    @ServerTimestamp
    val updatedAt: Timestamp? = null
)

enum class ChatMessageType(val wireValue: String) {
    TEXT("text"),
    VOICE("voice"),
    VIDEO_CIRCLE("video_circle"),
    RECIPE("recipe");

    companion object {
        fun fromWire(value: String): ChatMessageType =
            entries.firstOrNull { it.wireValue == value } ?: TEXT
    }
}

@Keep
@IgnoreExtraProperties
data class ChatMessage(
    @DocumentId
    val id: String = "",
    val chatId: String = "",
    val senderId: String = "",
    val senderName: String = "",
    val senderHandle: String = "",
    val senderInitial: String = "Ш",
    val senderColorHex: String = "",
    val senderBadgeKey: String = "",
    val memberUids: List<String> = emptyList(),
    val type: String = "text",
    val text: String = "",
    val mediaMime: String = "",
    val durationSec: Int = 0,
    val chunkCount: Int = 0,
    val inlineMediaBase64: String = "",
    val waveform: List<Int> = emptyList(),
    val recipeId: String = "",
    val recipeTitle: String = "",
    @ServerTimestamp
    val createdAt: Timestamp? = null,
    @ServerTimestamp
    val updatedAt: Timestamp? = null
) {
    val messageType: ChatMessageType
        get() = ChatMessageType.fromWire(type)
}

@Keep
@IgnoreExtraProperties
data class MediaChunk(
    @DocumentId
    val id: String = "",
    val chatId: String = "",
    val messageId: String = "",
    val senderId: String = "",
    val memberUids: List<String> = emptyList(),
    val chunkIndex: Int = 0,
    val totalChunks: Int = 1,
    val data: String = "",
    @ServerTimestamp
    val createdAt: Timestamp? = null
)
