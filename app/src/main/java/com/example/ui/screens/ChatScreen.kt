package com.example.ui.screens

import android.Manifest
import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.ContextWrapper
import android.content.pm.PackageManager
import android.view.WindowManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.GroupAdd
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PersonRemove
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.RestaurantMenu
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.media.VoicePlaybackState
import com.example.data.model.ChatMessage
import com.example.data.model.ChatMessageType
import com.example.data.model.ChatProfile
import com.example.data.model.ChatRoom
import com.example.data.model.UiState
import com.example.ui.components.ActiveChatCallOverlay
import com.example.ui.components.CircularVideoNotePlayer
import com.example.ui.components.FrostedBlurBackdrop
import com.example.ui.components.FrostedGlassButton
import com.example.ui.components.LiquidGlassCard
import com.example.ui.components.SubscriberNicknameRow
import com.example.ui.components.VectorSmileyBadge
import com.example.ui.components.VideoCircleRecorderOverlay
import com.example.ui.components.isAppDarkTheme
import com.example.ui.components.parseNickColorOrNull
import com.example.ui.i18n.LocalAppStrings
import com.example.ui.theme.AzureSecondary
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.viewmodel.ChatViewModel
import com.example.ui.viewmodel.VoiceRecordingUiState
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

@Composable
fun ChatScreen(
    chatViewModel: ChatViewModel,
    currentUserId: String,
    onBack: () -> Unit,
    onOpenRecipe: (String) -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val strings = LocalAppStrings.current

    // Anti-screenshot & screen-recording guard while viewing protected chat
    DisposableEffect(context) {
        val window = context.findActivity()?.window
        window?.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
        onDispose {
            window?.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
        }
    }

    val myProfile by chatViewModel.myProfile.collectAsStateWithLifecycle()
    val hasChatAccess by chatViewModel.hasChatAccess.collectAsStateWithLifecycle()
    val roomsState by chatViewModel.roomsState.collectAsStateWithLifecycle()
    val selectedChatId by chatViewModel.selectedChatId.collectAsStateWithLifecycle()
    val messagesState by chatViewModel.activeMessagesState.collectAsStateWithLifecycle()
    val voiceRecState by chatViewModel.voiceRecordingState.collectAsStateWithLifecycle()
    val voicePlayState by chatViewModel.voicePlaybackState.collectAsStateWithLifecycle()
    val activeVideoMsgId by chatViewModel.activeVideoMessageId.collectAsStateWithLifecycle()
    val mediaFiles by chatViewModel.mediaFiles.collectAsStateWithLifecycle()
    val loadingMediaIds by chatViewModel.loadingMediaIds.collectAsStateWithLifecycle()
    val isSendingMedia by chatViewModel.isSendingMedia.collectAsStateWithLifecycle()
    val statusMsg by chatViewModel.statusMessage.collectAsStateWithLifecycle()
    val adminLookupState by chatViewModel.adminLookupState.collectAsStateWithLifecycle()
    val isAdminUpdating by chatViewModel.isAdminUpdating.collectAsStateWithLifecycle()
    val isAdmin = chatViewModel.isAdmin

    LaunchedEffect(statusMsg) {
        val msg = statusMsg
        if (!msg.isNullOrBlank()) {
            onShowMessage(msg)
            chatViewModel.clearStatusMessage()
        }
    }

    var showCreateGroupDialog by remember { mutableStateOf(false) }
    var showJoinDialog by remember { mutableStateOf(false) }
    var showVideoRecorder by remember { mutableStateOf(false) }
    var showCustomizeDialog by remember { mutableStateOf(false) }
    var showAdminDialog by remember { mutableStateOf(false) }
    var groupToManage by remember { mutableStateOf<ChatRoom?>(null) }

    val voicePermLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            chatViewModel.startVoiceRecording()
        } else {
            onShowMessage(strings.chatVoicePermissionHint)
        }
    }

    val videoPermLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        val camOk = result[Manifest.permission.CAMERA] == true
        if (camOk) {
            showVideoRecorder = true
        } else {
            onShowMessage(strings.chatVideoPermissionHint)
        }
    }

    val rooms = (roomsState as? UiState.Success)?.data ?: emptyList()
    val activeRoom = rooms.firstOrNull { it.id == selectedChatId }

    val copyToClipboard: (String, String) -> Unit = { value, toast ->
        val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        cm.setPrimaryClip(ClipData.newPlainText("vkusdoma", value))
        onShowMessage(toast)
    }

    val startVoiceWithPermission = {
        val hasAudio = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
        if (hasAudio) {
            chatViewModel.startVoiceRecording()
        } else {
            voicePermLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    val startVideoCircleWithPermission = {
        val hasCam = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED
        val hasAudio = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
        if (hasCam && hasAudio) {
            showVideoRecorder = true
        } else {
            videoPermLauncher.launch(
                arrayOf(Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO)
            )
        }
    }

    if (!hasChatAccess) {
        ChatSubscriptionGateScreen(
            myProfile = myProfile,
            onBack = onBack,
            onCopyTag = { tag ->
                copyToClipboard("@$tag", strings.tagCopied)
            }
        )
        return
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth >= 820.dp

        BackHandler(enabled = !isWide && selectedChatId != null && !showVideoRecorder) {
            chatViewModel.selectChat(null)
        }
        BackHandler(enabled = showVideoRecorder) {
            showVideoRecorder = false
        }

        LaunchedEffect(isWide, rooms) {
            if (isWide && selectedChatId == null && rooms.isNotEmpty()) {
                chatViewModel.selectChat(rooms.first().id)
            }
        }

        if (isWide) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ChatRoomsPane(
                    myProfile = myProfile,
                    isAdmin = isAdmin,
                    hasSubscription = hasChatAccess,
                    roomsState = roomsState,
                    selectedChatId = selectedChatId,
                    onBack = onBack,
                    onSelectRoom = { chatViewModel.selectChat(it.id) },
                    onCreateGroupClick = { showCreateGroupDialog = true },
                    onJoinRoomClick = { showJoinDialog = true },
                    onCustomizeClick = { showCustomizeDialog = true },
                    onAdminGrantClick = {
                        chatViewModel.clearAdminLookup()
                        showAdminDialog = true
                    },
                    onCopyCode = { copyToClipboard(it, strings.chatCodeCopied) },
                    onCopyTag = { copyToClipboard("@$it", strings.tagCopied) },
                    modifier = Modifier
                        .width(356.dp)
                        .fillMaxHeight()
                )
                Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    if (activeRoom != null) {
                        ChatConversationPane(
                            room = activeRoom,
                            messagesState = messagesState,
                            currentUserId = currentUserId,
                            voiceRecState = voiceRecState,
                            voicePlayState = voicePlayState,
                            activeVideoMsgId = activeVideoMsgId,
                            mediaFiles = mediaFiles,
                            loadingMediaIds = loadingMediaIds,
                            isSendingMedia = isSendingMedia,
                            showBackButton = false,
                            onBack = {},
                            onCopyCode = { copyToClipboard(it, strings.chatCodeCopied) },
                            onManageGroup = { groupToManage = activeRoom },
                            onSendText = { chatViewModel.sendTextMessage(activeRoom, it) },
                            onStartVoice = startVoiceWithPermission,
                            onStopAndSendVoice = { chatViewModel.stopAndSendVoiceRecording(activeRoom) },
                            onCancelVoice = { chatViewModel.cancelVoiceRecording() },
                            onOpenVideoCircleRecorder = startVideoCircleWithPermission,
                            onToggleVoicePlay = { chatViewModel.toggleVoicePlayback(it) },
                            onToggleVideoPlay = { chatViewModel.toggleVideoCirclePlayback(it) },
                            onEnsureMediaCached = { chatViewModel.ensureMediaCached(it) },
                            onOpenRecipe = onOpenRecipe
                        )
                    } else {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(
                                text = strings.chatEmptyRoomsHint,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .imePadding()
            ) {
                if (activeRoom == null) {
                    ChatRoomsPane(
                        myProfile = myProfile,
                        isAdmin = isAdmin,
                        hasSubscription = hasChatAccess,
                        roomsState = roomsState,
                        selectedChatId = selectedChatId,
                        onBack = onBack,
                        onSelectRoom = { chatViewModel.selectChat(it.id) },
                        onCreateGroupClick = { showCreateGroupDialog = true },
                        onJoinRoomClick = { showJoinDialog = true },
                        onCustomizeClick = { showCustomizeDialog = true },
                        onAdminGrantClick = {
                            chatViewModel.clearAdminLookup()
                            showAdminDialog = true
                        },
                        onCopyCode = { copyToClipboard(it, strings.chatCodeCopied) },
                        onCopyTag = { copyToClipboard("@$it", strings.tagCopied) },
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    )
                } else {
                    ChatConversationPane(
                        room = activeRoom,
                        messagesState = messagesState,
                        currentUserId = currentUserId,
                        voiceRecState = voiceRecState,
                        voicePlayState = voicePlayState,
                        activeVideoMsgId = activeVideoMsgId,
                        mediaFiles = mediaFiles,
                        loadingMediaIds = loadingMediaIds,
                        isSendingMedia = isSendingMedia,
                        showBackButton = true,
                        onBack = { chatViewModel.selectChat(null) },
                        onCopyCode = { copyToClipboard(it, strings.chatCodeCopied) },
                        onManageGroup = { groupToManage = activeRoom },
                        onSendText = { chatViewModel.sendTextMessage(activeRoom, it) },
                        onStartVoice = startVoiceWithPermission,
                        onStopAndSendVoice = { chatViewModel.stopAndSendVoiceRecording(activeRoom) },
                        onCancelVoice = { chatViewModel.cancelVoiceRecording() },
                        onOpenVideoCircleRecorder = startVideoCircleWithPermission,
                        onToggleVoicePlay = { chatViewModel.toggleVoicePlayback(it) },
                        onToggleVideoPlay = { chatViewModel.toggleVideoCirclePlayback(it) },
                        onEnsureMediaCached = { chatViewModel.ensureMediaCached(it) },
                        onOpenRecipe = onOpenRecipe
                    )
                }
            }
        }

        if (showVideoRecorder && activeRoom != null) {
            VideoCircleRecorderOverlay(
                onCancel = { showVideoRecorder = false },
                onVideoRecorded = { file, durationSec ->
                    showVideoRecorder = false
                    chatViewModel.sendVideoCircle(activeRoom, file, durationSec)
                }
            )
        }
    }

    if (showCreateGroupDialog) {
        var groupTitle by remember { mutableStateOf("") }
        var inviteTagsInput by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showCreateGroupDialog = false },
            title = { Text(strings.chatCreateGroupTitle) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = groupTitle,
                        onValueChange = { groupTitle = it },
                        placeholder = { Text(strings.chatRoomTitleHint) },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("create_chat_title_input")
                    )
                    OutlinedTextField(
                        value = inviteTagsInput,
                        onValueChange = { inviteTagsInput = it },
                        placeholder = { Text(strings.chatInviteTagsHint) },
                        singleLine = false,
                        maxLines = 2,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("create_chat_invite_tags_input")
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (groupTitle.isNotBlank()) {
                            val tags = inviteTagsInput
                                .split(',', ' ', ';', '\n')
                                .map { it.trim() }
                                .filter { it.isNotBlank() }
                            chatViewModel.createGroupRoom(groupTitle, tags)
                            showCreateGroupDialog = false
                        }
                    },
                    modifier = Modifier.testTag("confirm_create_chat_button")
                ) {
                    Text(strings.chatCreateGroupTitle)
                }
            },
            dismissButton = {
                TextButton(onClick = { showCreateGroupDialog = false }) {
                    Text(strings.close)
                }
            }
        )
    }

    if (showJoinDialog) {
        var codeOrTagInput by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showJoinDialog = false },
            title = { Text(strings.chatJoinByCode) },
            text = {
                OutlinedTextField(
                    value = codeOrTagInput,
                    onValueChange = { codeOrTagInput = it },
                    placeholder = { Text("@chef_ivan / VK... / X9K2P1") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("join_chat_code_input")
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (codeOrTagInput.isNotBlank()) {
                            chatViewModel.joinByCode(codeOrTagInput)
                            showJoinDialog = false
                        }
                    },
                    modifier = Modifier.testTag("confirm_join_chat_button")
                ) {
                    Text(strings.chatJoinByCode)
                }
            },
            dismissButton = {
                TextButton(onClick = { showJoinDialog = false }) {
                    Text(strings.close)
                }
            }
        )
    }

    if (showCustomizeDialog) {
        SubscriberCustomizationDialog(
            profile = myProfile,
            hasSubscription = hasChatAccess,
            isAdmin = isAdmin,
            onDismiss = { showCustomizeDialog = false },
            onSave = { name, colorHex, badgeKey ->
                chatViewModel.updateSubscriptionPerks(
                    displayName = name,
                    nickColorHex = colorHex,
                    badgeKey = badgeKey
                ) {
                    showCustomizeDialog = false
                }
            }
        )
    }

    if (showAdminDialog && isAdmin) {
        AdminGrantSubscriptionDialog(
            lookupState = adminLookupState,
            isUpdating = isAdminUpdating,
            onDismiss = { showAdminDialog = false },
            onLookup = { chatViewModel.adminLookupByTag(it) },
            onSetSubscription = { handle, grant ->
                chatViewModel.adminSetSubscriptionByTag(handle, grant)
            }
        )
    }

    val managingRoom = groupToManage?.let { target ->
        rooms.firstOrNull { it.id == target.id } ?: target
    }
    if (managingRoom != null) {
        var tagToAdd by remember { mutableStateOf("") }
        val isCreator = managingRoom.creatorId == currentUserId
        AlertDialog(
            onDismissRequest = { groupToManage = null },
            title = { Text(strings.chatGroupManageTitle) },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.VerifiedUser,
                            contentDescription = null,
                            tint = EmeraldPrimary,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = strings.chatSecurityBadge,
                            style = MaterialTheme.typography.labelMedium,
                            color = EmeraldPrimary
                        )
                    }

                    if (managingRoom.joinCode.isNotBlank()) {
                        LiquidGlassCard(
                            onClick = { copyToClipboard(managingRoom.joinCode, strings.chatCodeCopied) },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = strings.chatRoomCodePrefix,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = managingRoom.joinCode,
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                Icon(
                                    imageVector = Icons.Rounded.ContentCopy,
                                    contentDescription = strings.chatCopyCode,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }

                    if (isCreator && managingRoom.roomType == "group") {
                        OutlinedTextField(
                            value = tagToAdd,
                            onValueChange = { tagToAdd = it.trim().lowercase() },
                            placeholder = { Text("@chef_ivan") },
                            label = { Text(strings.chatAddMemberByTag) },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("group_add_member_tag_input")
                        )
                        FrostedGlassButton(
                            onClick = {
                                if (tagToAdd.isNotBlank()) {
                                    chatViewModel.inviteMemberByTag(managingRoom, tagToAdd) {
                                        tagToAdd = ""
                                    }
                                }
                            },
                            enabled = tagToAdd.isNotBlank(),
                            isAccent = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("group_add_member_confirm")
                        ) {
                            Text(strings.chatAddMemberByTag, color = Color.White)
                        }

                        HorizontalDivider()
                        Text(
                            text = "${strings.chatMembersCountPrefix}: ${managingRoom.memberUids.size}",
                            style = MaterialTheme.typography.labelLarge
                        )
                        managingRoom.memberUids.forEach { memberUid ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (memberUid == managingRoom.creatorId) {
                                        "${memberUid.take(8)}… (${strings.chatCreatorBadge})"
                                    } else {
                                        "UID: ${memberUid.take(12)}…"
                                    },
                                    fontFamily = JetBrainsMonoFontFamily,
                                    style = MaterialTheme.typography.labelMedium
                                )
                                if (memberUid != currentUserId) {
                                    IconButton(
                                        onClick = {
                                            chatViewModel.removeMemberFromGroup(managingRoom, memberUid)
                                        },
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.PersonRemove,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.error,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { groupToManage = null }) {
                    Text(strings.close)
                }
            }
        )
    }
}

@Composable
private fun ChatSubscriptionGateScreen(
    myProfile: ChatProfile?,
    onBack: () -> Unit,
    onCopyTag: (String) -> Unit
) {
    val strings = LocalAppStrings.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FrostedGlassButton(
                onClick = onBack,
                shape = CircleShape,
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier
                    .size(44.dp)
                    .testTag("chat_gate_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = strings.back,
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
            Text(
                text = strings.chatTitle,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            LiquidGlassCard(modifier = Modifier.widthIn(max = 460.dp)) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(Brush.linearGradient(listOf(EmeraldPrimary, AzureSecondary))),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lock,
                                contentDescription = null,
                                tint = Color.White
                            )
                        }
                        Column {
                            Text(
                                text = strings.subGateTitle,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = strings.subStatusInactive,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }

                    Text(
                        text = strings.subGateDesc,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Text(text = strings.subPerkColor, style = MaterialTheme.typography.bodyMedium)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = strings.subPerkSmiley,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.weight(1f)
                        )
                        VectorSmileyBadge(badgeKey = "chef_smile", size = 22.dp)
                        VectorSmileyBadge(badgeKey = "star_eyes", size = 22.dp)
                    }
                    Text(text = strings.subPerkChat, style = MaterialTheme.typography.bodyMedium)

                    val myHandle = myProfile?.handle.orEmpty()
                    if (myHandle.isNotBlank()) {
                        HorizontalDivider()
                        Text(
                            text = strings.subContactAdminHint,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FrostedGlassButton(
                            onClick = { onCopyTag(myHandle) },
                            isAccent = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("gate_copy_tag_button")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.ContentCopy, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                                Text(
                                    text = "@$myHandle",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ChatRoomsPane(
    myProfile: ChatProfile?,
    isAdmin: Boolean,
    hasSubscription: Boolean,
    roomsState: UiState<List<ChatRoom>>,
    selectedChatId: String?,
    onBack: () -> Unit,
    onSelectRoom: (ChatRoom) -> Unit,
    onCreateGroupClick: () -> Unit,
    onJoinRoomClick: () -> Unit,
    onCustomizeClick: () -> Unit,
    onAdminGrantClick: () -> Unit,
    onCopyCode: (String) -> Unit,
    onCopyTag: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = LocalAppStrings.current

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            FrostedGlassButton(
                onClick = onBack,
                shape = CircleShape,
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier
                    .size(44.dp)
                    .testTag("chat_lobby_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = strings.back,
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = strings.chatTitle,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Shield,
                        contentDescription = null,
                        tint = EmeraldPrimary,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = strings.chatSecurityBadge,
                        style = MaterialTheme.typography.labelSmall,
                        color = EmeraldPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            FrostedGlassButton(
                onClick = onCustomizeClick,
                shape = CircleShape,
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier
                    .size(42.dp)
                    .testTag("chat_customize_profile_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Palette,
                    contentDescription = strings.subCustomizeTitle,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        // Personal profile + @tag + invite code card
        if (myProfile != null) {
            LiquidGlassCard(
                onClick = {
                    if (myProfile.handle.isNotBlank()) onCopyTag(myProfile.handle)
                    else if (myProfile.inviteCode.isNotBlank()) onCopyCode(myProfile.inviteCode)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        SubscriberNicknameRow(
                            displayName = myProfile.displayName,
                            handle = myProfile.handle,
                            colorHex = if (hasSubscription) myProfile.nickColorHex else "",
                            badgeKey = if (hasSubscription) myProfile.badgeKey else "",
                            badgeSize = 18.dp
                        )
                        if (myProfile.inviteCode.isNotBlank()) {
                            Text(
                                text = "${strings.chatMyCodeLabel}: ${myProfile.inviteCode}",
                                fontFamily = JetBrainsMonoFontFamily,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f))
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ContentCopy,
                            contentDescription = strings.chatCopyCode,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = if (myProfile.handle.isNotBlank()) "@${myProfile.handle}" else strings.chatCopyCode,
                            fontFamily = JetBrainsMonoFontFamily,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        // Admin grant subscription button
        if (isAdmin) {
            FrostedGlassButton(
                onClick = onAdminGrantClick,
                isAccent = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("chat_admin_grant_button")
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AdminPanelSettings,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = strings.adminButtonLabel,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        // Actions: Create Group / Join by @tag or code
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            FrostedGlassButton(
                onClick = onCreateGroupClick,
                isAccent = true,
                modifier = Modifier
                    .weight(1f)
                    .testTag("create_chat_room_button")
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(Icons.Rounded.Groups, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                    Text(strings.chatCreateGroupTitle, color = Color.White, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }

            FrostedGlassButton(
                onClick = onJoinRoomClick,
                modifier = Modifier
                    .weight(1f)
                    .testTag("join_chat_room_button")
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.GroupAdd,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = strings.chatJoinByCode,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        when (roomsState) {
            is UiState.Loading -> {
                Box(modifier = Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is UiState.Error -> {
                LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = roomsState.message,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
            is UiState.Success -> {
                if (roomsState.data.isEmpty()) {
                    LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Forum,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(36.dp)
                            )
                            Text(
                                text = strings.chatEmptyRoomsHint,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        items(roomsState.data, key = { it.id }) { room ->
                            val isSelected = room.id == selectedChatId
                            LiquidGlassCard(
                                onClick = { onSelectRoom(room) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .then(
                                        if (isSelected) {
                                            Modifier.border(
                                                width = 1.5.dp,
                                                color = MaterialTheme.colorScheme.primary,
                                                shape = RoundedCornerShape(18.dp)
                                            )
                                        } else Modifier
                                    )
                                    .testTag("chat_room_${room.id}")
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(46.dp)
                                            .clip(CircleShape)
                                            .background(
                                                Brush.linearGradient(listOf(EmeraldPrimary, AzureSecondary))
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = room.title.firstOrNull()?.uppercase() ?: "К",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White
                                        )
                                    }

                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = room.title,
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.SemiBold,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                modifier = Modifier.weight(1f)
                                            )
                                            if (room.roomType == "group" && room.joinCode.isNotBlank()) {
                                                Text(
                                                    text = room.joinCode,
                                                    fontFamily = JetBrainsMonoFontFamily,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.primary,
                                                    modifier = Modifier
                                                        .clip(RoundedCornerShape(8.dp))
                                                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
                                                        .clickable { onCopyCode(room.joinCode) }
                                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                        Spacer(modifier = Modifier.height(2.dp))
                                        val preview = if (room.lastMessageText.isNotBlank()) {
                                            val prefix = if (room.lastSenderName.isNotBlank()) "${room.lastSenderName}: " else ""
                                            "$prefix${room.lastMessageText}"
                                        } else {
                                            "${strings.chatMembersCountPrefix}: ${room.memberUids.size}"
                                        }
                                        Text(
                                            text = preview,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ChatConversationPane(
    room: ChatRoom,
    messagesState: UiState<List<ChatMessage>>,
    currentUserId: String,
    voiceRecState: VoiceRecordingUiState,
    voicePlayState: VoicePlaybackState,
    activeVideoMsgId: String?,
    mediaFiles: Map<String, File>,
    loadingMediaIds: Set<String>,
    isSendingMedia: Boolean,
    showBackButton: Boolean,
    onBack: () -> Unit,
    onCopyCode: (String) -> Unit,
    onManageGroup: () -> Unit,
    onSendText: (String) -> Unit,
    onStartVoice: () -> Unit,
    onStopAndSendVoice: () -> Unit,
    onCancelVoice: () -> Unit,
    onOpenVideoCircleRecorder: () -> Unit,
    onToggleVoicePlay: (ChatMessage) -> Unit,
    onToggleVideoPlay: (ChatMessage) -> Unit,
    onEnsureMediaCached: (ChatMessage) -> Unit,
    onOpenRecipe: (String) -> Unit
) {
    val strings = LocalAppStrings.current
    val isDark = isAppDarkTheme()
    var messageInput by remember(room.id) { mutableStateOf("") }
    var activeCallType by remember { mutableStateOf<String?>(null) }
    val listState = rememberLazyListState()

    val messages = (messagesState as? UiState.Success)?.data ?: emptyList()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // Minimalist Frosted Thread Header with security badge & group management
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp)
                .clip(RoundedCornerShape(20.dp))
                .border(1.dp, if (isDark) Color(0x26FFFFFF) else Color(0x14000000), RoundedCornerShape(20.dp))
        ) {
            FrostedBlurBackdrop(
                shape = RoundedCornerShape(20.dp),
                isDark = isDark,
                blurRadius = 16.dp,
                tintAlpha = if (isDark) 0.78f else 0.88f,
                modifier = Modifier.matchParentSize()
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (showBackButton) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .size(40.dp)
                            .testTag("chat_thread_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = strings.back,
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(Brush.linearGradient(listOf(EmeraldPrimary, AzureSecondary))),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = room.title.firstOrNull()?.uppercase() ?: "К",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = room.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false)
                        )
                        Icon(
                            imageVector = Icons.Rounded.VerifiedUser,
                            contentDescription = strings.chatSecurityBadge,
                            tint = EmeraldPrimary,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                    Text(
                        text = "${strings.chatMembersCountPrefix}: ${room.memberUids.size}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(
                    onClick = { activeCallType = "audio" },
                    modifier = Modifier.size(38.dp).testTag("start_audio_call")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Call,
                        contentDescription = "Аудиозвонок",
                        tint = EmeraldPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                }
                IconButton(
                    onClick = { activeCallType = "video" },
                    modifier = Modifier.size(38.dp).testTag("start_video_call")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Videocam,
                        contentDescription = "Видеозвонок",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                }

                if (room.roomType == "group") {
                    IconButton(
                        onClick = onManageGroup,
                        modifier = Modifier
                            .size(38.dp)
                            .testTag("manage_group_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.GroupAdd,
                            contentDescription = strings.chatGroupManageTitle,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    if (room.joinCode.isNotBlank()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f))
                                .clickable { onCopyCode(room.joinCode) }
                                .padding(horizontal = 8.dp, vertical = 6.dp)
                                .testTag("copy_room_code_chip")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ContentCopy,
                                contentDescription = strings.chatCopyCode,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = room.joinCode,
                                fontFamily = JetBrainsMonoFontFamily,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }

        if (activeCallType != null) {
            ActiveChatCallOverlay(
                roomTitle = room.title,
                isVideoCall = activeCallType == "video",
                onEndCall = { activeCallType = null }
            )
        }

        // Messages Area
        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            when (messagesState) {
                is UiState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                is UiState.Error -> {
                    Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
                        Text(text = messagesState.message, color = MaterialTheme.colorScheme.error)
                    }
                }
                is UiState.Success -> {
                    if (messages.isEmpty()) {
                        Box(
                            modifier = Modifier.fillMaxSize().padding(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            LiquidGlassCard(modifier = Modifier.widthIn(max = 360.dp)) {
                                Column(
                                    modifier = Modifier.padding(20.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Videocam,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(34.dp)
                                    )
                                    Text(
                                        text = strings.chatNoMessagesTitle,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = strings.chatNoMessagesHint,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    } else {
                        LazyColumn(
                            state = listState,
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(messages, key = { it.id }) { msg ->
                                if (msg.messageType == ChatMessageType.VOICE ||
                                    msg.messageType == ChatMessageType.VIDEO_CIRCLE
                                ) {
                                    LaunchedEffect(msg.id) {
                                        onEnsureMediaCached(msg)
                                    }
                                }
                                val isMine = msg.senderId == currentUserId
                                ChatMessageRow(
                                    message = msg,
                                    isMine = isMine,
                                    voicePlayState = voicePlayState,
                                    isVideoPlaying = activeVideoMsgId == msg.id,
                                    cachedFile = mediaFiles[msg.id],
                                    isLoadingMedia = msg.id in loadingMediaIds,
                                    onToggleVoicePlay = { onToggleVoicePlay(msg) },
                                    onToggleVideoPlay = { onToggleVideoPlay(msg) },
                                    onOpenRecipe = onOpenRecipe
                                )
                            }
                        }
                    }
                }
            }
        }

        AnimatedVisibility(visible = isSendingMedia) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                Text(
                    text = "${strings.chatSend}...",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        // Glisse Blurred Composer Bar
        ChatComposerBar(
            text = messageInput,
            onTextChange = { messageInput = it },
            voiceRecState = voiceRecState,
            isSendingMedia = isSendingMedia,
            onSendText = {
                val toSend = messageInput
                if (toSend.isNotBlank()) {
                    messageInput = ""
                    onSendText(toSend)
                }
            },
            onStartVoice = onStartVoice,
            onStopAndSendVoice = onStopAndSendVoice,
            onCancelVoice = onCancelVoice,
            onOpenVideoCircle = onOpenVideoCircleRecorder
        )
    }
}

@Composable
private fun ChatMessageRow(
    message: ChatMessage,
    isMine: Boolean,
    voicePlayState: VoicePlaybackState,
    isVideoPlaying: Boolean,
    cachedFile: File?,
    isLoadingMedia: Boolean,
    onToggleVoicePlay: () -> Unit,
    onToggleVideoPlay: () -> Unit,
    onOpenRecipe: (String) -> Unit
) {
    val isDark = isAppDarkTheme()
    val timeText = remember(message.createdAt) {
        val d = message.createdAt?.toDate() ?: Date()
        SimpleDateFormat("HH:mm", Locale.getDefault()).format(d)
    }
    val senderCustomColor = remember(message.senderColorHex) {
        parseNickColorOrNull(message.senderColorHex)
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isMine) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Bottom
    ) {
        if (!isMine) {
            val avatarTint = senderCustomColor ?: MaterialTheme.colorScheme.primary
            Box(
                modifier = Modifier
                    .padding(end = 6.dp)
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(avatarTint.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = message.senderInitial,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = avatarTint
                )
            }
        }

        Column(
            horizontalAlignment = if (isMine) Alignment.End else Alignment.Start,
            modifier = Modifier.widthIn(max = 290.dp)
        ) {
            if (!isMine || message.senderColorHex.isNotBlank() || message.senderBadgeKey.isNotBlank()) {
                SubscriberNicknameRow(
                    displayName = message.senderName,
                    handle = if (!isMine) message.senderHandle else "",
                    colorHex = message.senderColorHex,
                    badgeKey = message.senderBadgeKey,
                    defaultColor = MaterialTheme.colorScheme.primary,
                    showHandle = !isMine && message.senderHandle.isNotBlank(),
                    badgeSize = 15.dp,
                    modifier = Modifier.padding(start = 6.dp, end = 6.dp, bottom = 2.dp)
                )
            }

            when (message.messageType) {
                ChatMessageType.VIDEO_CIRCLE -> {
                    CircularVideoNotePlayer(
                        videoFile = cachedFile,
                        isLoadingMedia = isLoadingMedia,
                        durationSec = message.durationSec,
                        isActivePlayer = isVideoPlaying,
                        onRequestPlayToggle = onToggleVideoPlay
                    )
                    Text(
                        text = timeText,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 3.dp, start = 6.dp, end = 6.dp)
                    )
                }

                ChatMessageType.VOICE -> {
                    val isThisActive = voicePlayState.activeMessageId == message.id
                    val isPlaying = isThisActive && voicePlayState.isPlaying
                    val progress = if (isThisActive) voicePlayState.progress else 0f
                    val shownSec = if (isThisActive && voicePlayState.currentSec > 0) {
                        voicePlayState.currentSec
                    } else message.durationSec

                    val bubbleBg = if (isMine) {
                        Brush.linearGradient(listOf(MaterialTheme.colorScheme.primary, AzureSecondary))
                    } else {
                        Brush.linearGradient(
                            if (isDark) listOf(Color(0xD9242938), Color(0xD91B1F2B))
                            else listOf(Color(0xF0FFFFFF), Color(0xF0F2F5FA))
                        )
                    }
                    val fgColor = if (isMine) Color.White else MaterialTheme.colorScheme.onSurface

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(bubbleBg)
                            .border(
                                1.dp,
                                if (isMine) Color.White.copy(alpha = 0.22f) else Color(0x16000000),
                                RoundedCornerShape(20.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(fgColor.copy(alpha = 0.16f))
                                    .clickable(onClick = onToggleVoicePlay),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isLoadingMedia) {
                                    CircularProgressIndicator(
                                        color = fgColor,
                                        strokeWidth = 2.dp,
                                        modifier = Modifier.size(18.dp)
                                    )
                                } else {
                                    Icon(
                                        imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                        contentDescription = null,
                                        tint = fgColor,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }

                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                val bars = message.waveform.ifEmpty { List(24) { 35 } }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                                    modifier = Modifier.height(26.dp)
                                ) {
                                    bars.forEachIndexed { idx, amp ->
                                        val frac = (idx + 1).toFloat() / bars.size.toFloat()
                                        val filled = frac <= progress
                                        val barHeightDp = ((amp / 100f) * 22f).coerceIn(4f, 24f).dp
                                        Box(
                                            modifier = Modifier
                                                .width(3.dp)
                                                .height(barHeightDp)
                                                .clip(CircleShape)
                                                .background(
                                                    if (filled) fgColor else fgColor.copy(alpha = 0.36f)
                                                )
                                        )
                                    }
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "0:${shownSec.toString().padStart(2, '0')}",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = fgColor.copy(alpha = 0.85f)
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = timeText,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = fgColor.copy(alpha = 0.72f)
                                    )
                                }
                            }
                        }
                    }
                }

                ChatMessageType.RECIPE -> {
                    val bubbleBg = if (isMine) {
                        Brush.linearGradient(listOf(EmeraldPrimary, AzureSecondary))
                    } else {
                        Brush.linearGradient(
                            if (isDark) listOf(Color(0xD9242938), Color(0xD91B1F2B))
                            else listOf(Color(0xF5FFFFFF), Color(0xF5EFF4FB))
                        )
                    }
                    val fg = if (isMine) Color.White else MaterialTheme.colorScheme.onSurface
                    Column(
                        modifier = Modifier
                            .clip(RoundedCornerShape(18.dp))
                            .background(bubbleBg)
                            .border(1.dp, Color(0x18000000), RoundedCornerShape(18.dp))
                            .clickable(enabled = message.recipeId.isNotBlank()) {
                                onOpenRecipe(message.recipeId)
                            }
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.RestaurantMenu,
                                contentDescription = null,
                                tint = fg,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = message.recipeTitle,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = fg
                            )
                        }
                        if (message.text.isNotBlank()) {
                            Text(
                                text = message.text,
                                style = MaterialTheme.typography.bodyMedium,
                                color = fg.copy(alpha = 0.9f)
                            )
                        }
                        Text(
                            text = timeText,
                            style = MaterialTheme.typography.labelSmall,
                            color = fg.copy(alpha = 0.7f),
                            modifier = Modifier.align(Alignment.End)
                        )
                    }
                }

                ChatMessageType.TEXT -> {
                    val bubbleBg = if (isMine) {
                        Brush.linearGradient(listOf(MaterialTheme.colorScheme.primary, AzureSecondary))
                    } else {
                        Brush.linearGradient(
                            if (isDark) listOf(Color(0xD9242938), Color(0xD91B1F2B))
                            else listOf(Color(0xF5FFFFFF), Color(0xF5F3F6FB))
                        )
                    }
                    val fg = if (isMine) Color.White else MaterialTheme.colorScheme.onSurface
                    Column(
                        modifier = Modifier
                            .clip(
                                RoundedCornerShape(
                                    topStart = 18.dp,
                                    topEnd = 18.dp,
                                    bottomStart = if (isMine) 18.dp else 6.dp,
                                    bottomEnd = if (isMine) 6.dp else 18.dp
                                )
                            )
                            .background(bubbleBg)
                            .border(
                                1.dp,
                                if (isMine) Color.White.copy(alpha = 0.22f) else Color(0x14000000),
                                RoundedCornerShape(18.dp)
                            )
                            .padding(horizontal = 14.dp, vertical = 9.dp)
                    ) {
                        Text(
                            text = message.text,
                            style = MaterialTheme.typography.bodyLarge,
                            color = fg
                        )
                        Text(
                            text = timeText,
                            style = MaterialTheme.typography.labelSmall,
                            color = fg.copy(alpha = 0.72f),
                            modifier = Modifier
                                .align(Alignment.End)
                                .padding(top = 2.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ChatComposerBar(
    text: String,
    onTextChange: (String) -> Unit,
    voiceRecState: VoiceRecordingUiState,
    isSendingMedia: Boolean,
    onSendText: () -> Unit,
    onStartVoice: () -> Unit,
    onStopAndSendVoice: () -> Unit,
    onCancelVoice: () -> Unit,
    onOpenVideoCircle: () -> Unit
) {
    val strings = LocalAppStrings.current
    val isDark = isAppDarkTheme()
    val border = if (isDark) Color(0x28FFFFFF) else Color(0x16000000)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 10.dp)
            .clip(CircleShape)
            .border(1.dp, border, CircleShape)
    ) {
        FrostedBlurBackdrop(
            shape = CircleShape,
            isDark = isDark,
            blurRadius = 18.dp,
            tintAlpha = if (isDark) 0.82f else 0.90f,
            modifier = Modifier.matchParentSize()
        )

        if (voiceRecState.isRecording) {
            val pulse by rememberInfiniteTransition(label = "rec_pulse").animateFloat(
                initialValue = 0.35f,
                targetValue = 1f,
                animationSpec = infiniteRepeatable(tween(550), RepeatMode.Reverse),
                label = "rec_pulse_alpha"
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    onClick = onCancelVoice,
                    modifier = Modifier
                        .size(44.dp)
                        .testTag("voice_cancel_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = strings.chatCancelVoice,
                        tint = MaterialTheme.colorScheme.error
                    )
                }

                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .alpha(pulse)
                        .clip(CircleShape)
                        .background(Color(0xFFFF453A))
                )
                Text(
                    text = "0:${voiceRecState.elapsedSec.toString().padStart(2, '0')}",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Row(
                    modifier = Modifier
                        .weight(1f)
                        .height(26.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    voiceRecState.liveWaveform.forEach { amp ->
                        val h = ((amp / 100f) * 22f).coerceIn(4f, 24f).dp
                        Box(
                            modifier = Modifier
                                .width(3.dp)
                                .height(h)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary)
                        )
                    }
                }

                FrostedGlassButton(
                    onClick = onStopAndSendVoice,
                    isAccent = true,
                    shape = CircleShape,
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier
                        .size(44.dp)
                        .testTag("voice_send_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.Send,
                        contentDescription = strings.chatStopVoice,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                IconButton(
                    onClick = onOpenVideoCircle,
                    enabled = !isSendingMedia,
                    modifier = Modifier
                        .size(44.dp)
                        .testTag("chat_video_circle_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Videocam,
                        contentDescription = strings.chatRecordVideo,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    if (text.isEmpty()) {
                        Text(
                            text = strings.chatMessagePlaceholder,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    BasicTextField(
                        value = text,
                        onValueChange = onTextChange,
                        textStyle = MaterialTheme.typography.bodyLarge.copy(
                            color = MaterialTheme.colorScheme.onSurface
                        ),
                        cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                        maxLines = 4,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("chat_text_input")
                    )
                }

                if (text.isNotBlank()) {
                    FrostedGlassButton(
                        onClick = onSendText,
                        isAccent = true,
                        shape = CircleShape,
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier
                            .size(44.dp)
                            .testTag("chat_send_text_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Send,
                            contentDescription = strings.chatSend,
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                } else {
                    FrostedGlassButton(
                        onClick = onStartVoice,
                        enabled = !isSendingMedia,
                        isAccent = true,
                        shape = CircleShape,
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier
                            .size(44.dp)
                            .testTag("chat_record_voice_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Mic,
                            contentDescription = strings.chatRecordVoice,
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}
