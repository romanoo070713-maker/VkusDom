package com.example.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.media.VoiceNotePlayer
import com.example.data.media.VoiceNoteRecorder
import com.example.data.media.VoicePlaybackState
import com.example.data.model.ChatMessage
import com.example.data.model.ChatMessageType
import com.example.data.model.ChatProfile
import com.example.data.model.ChatRoom
import com.example.data.model.TagLookupResult
import com.example.data.model.UiState
import com.example.data.repository.ChatRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.File

data class VoiceRecordingUiState(
    val isRecording: Boolean = false,
    val elapsedSec: Int = 0,
    val liveWaveform: List<Int> = emptyList()
)

class ChatViewModel(
    private val repository: ChatRepository,
    private val appContext: Context,
    private val currentUserId: String,
    private val currentUserName: String
) : ViewModel() {

    private val voiceRecorder = VoiceNoteRecorder(appContext)
    private val voicePlayer = VoiceNotePlayer(viewModelScope)
    private var voiceTickerJob: Job? = null

    val voicePlaybackState: StateFlow<VoicePlaybackState> = voicePlayer.state

    private val _voiceRecordingState = MutableStateFlow(VoiceRecordingUiState())
    val voiceRecordingState: StateFlow<VoiceRecordingUiState> = _voiceRecordingState.asStateFlow()

    private val _selectedChatId = MutableStateFlow<String?>(null)
    val selectedChatId: StateFlow<String?> = _selectedChatId.asStateFlow()

    private val _activeVideoMessageId = MutableStateFlow<String?>(null)
    val activeVideoMessageId: StateFlow<String?> = _activeVideoMessageId.asStateFlow()

    private val _mediaFiles = MutableStateFlow<Map<String, File>>(emptyMap())
    val mediaFiles: StateFlow<Map<String, File>> = _mediaFiles.asStateFlow()

    private val _loadingMediaIds = MutableStateFlow<Set<String>>(emptySet())
    val loadingMediaIds: StateFlow<Set<String>> = _loadingMediaIds.asStateFlow()

    private val _isSendingMedia = MutableStateFlow(false)
    val isSendingMedia: StateFlow<Boolean> = _isSendingMedia.asStateFlow()

    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    private val _profileLoaded = MutableStateFlow(false)
    val profileLoaded: StateFlow<Boolean> = _profileLoaded.asStateFlow()

    private val _isClaimingTag = MutableStateFlow(false)
    val isClaimingTag: StateFlow<Boolean> = _isClaimingTag.asStateFlow()

    private val _tagClaimError = MutableStateFlow<String?>(null)
    val tagClaimError: StateFlow<String?> = _tagClaimError.asStateFlow()

    private val _adminLookupState = MutableStateFlow<UiState<TagLookupResult>?>(null)
    val adminLookupState: StateFlow<UiState<TagLookupResult>?> = _adminLookupState.asStateFlow()

    private val _isAdminUpdating = MutableStateFlow(false)
    val isAdminUpdating: StateFlow<Boolean> = _isAdminUpdating.asStateFlow()

    val isAdmin: Boolean
        get() = repository.isCurrentUserAdmin()

    val myProfile: StateFlow<ChatProfile?> = repository.observeMyProfile(currentUserId)
        .catch { emit(null) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val hasChatAccess: StateFlow<Boolean> = myProfile
        .map { profile -> isAdmin || profile?.subscribed == true }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), isAdmin)

    @Suppress("OPT_IN_USAGE")
    val roomsState: StateFlow<UiState<List<ChatRoom>>> = hasChatAccess
        .flatMapLatest { allowed ->
            if (!allowed) {
                flowOf(UiState.Success(emptyList()))
            } else {
                repository.observeChatRooms(currentUserId)
                    .map<List<ChatRoom>, UiState<List<ChatRoom>>> { UiState.Success(it) }
                    .catch { e -> emit(UiState.Error(e.localizedMessage ?: "Ошибка загрузки чатов")) }
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UiState.Loading)

    @Suppress("OPT_IN_USAGE")
    val activeMessagesState: StateFlow<UiState<List<ChatMessage>>> =
        combine(_selectedChatId, hasChatAccess) { chatId, allowed -> chatId to allowed }
            .flatMapLatest { (chatId, allowed) ->
                if (!allowed || chatId.isNullOrBlank()) {
                    flowOf(UiState.Success(emptyList()))
                } else {
                    repository.observeMessages(chatId, currentUserId)
                        .map<List<ChatMessage>, UiState<List<ChatMessage>>> { UiState.Success(it) }
                        .catch { e -> emit(UiState.Error(e.localizedMessage ?: "Ошибка загрузки сообщений")) }
                }
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UiState.Loading)

    init {
        viewModelScope.launch {
            repository.ensureProfileInitialized(
                userId = currentUserId,
                displayName = currentUserName,
                starterRoomTitle = "Моя кухня"
            )
            _profileLoaded.value = true
        }

        // Automatically create starter room as soon as subscription is activated
        viewModelScope.launch {
            var initializedRoom = false
            hasChatAccess.collect { allowed ->
                if (allowed && !initializedRoom) {
                    initializedRoom = true
                    repository.ensureStarterRoomIfSubscribed(
                        userId = currentUserId,
                        starterRoomTitle = "Моя кухня"
                    )
                }
            }
        }
    }

    fun selectChat(chatId: String?) {
        if (_selectedChatId.value != chatId) {
            voicePlayer.stop()
            _activeVideoMessageId.value = null
            _selectedChatId.value = chatId
        }
    }

    fun clearStatusMessage() {
        _statusMessage.value = null
    }

    fun claimAdminWithKey(secretKey: String, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            val res = repository.claimAdminWithKey(secretKey)
            res.onSuccess {
                _statusMessage.value = "Права администратора успешно получены!"
                onSuccess()
            }.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "Неверный секретный ключ"
            }
        }
    }

    fun clearTagClaimError() {
        _tagClaimError.value = null
    }

    fun clearAdminLookup() {
        _adminLookupState.value = null
    }

    fun claimHandle(rawHandle: String, displayName: String) {
        if (_isClaimingTag.value) return
        viewModelScope.launch {
            _isClaimingTag.value = true
            _tagClaimError.value = null
            val res = repository.claimUserHandle(
                userId = currentUserId,
                rawHandle = rawHandle,
                displayName = displayName
            )
            _isClaimingTag.value = false
            res.onSuccess { claimed ->
                _statusMessage.value = "Тег @$claimed закреплён за вашим аккаунтом"
            }.onFailure { err ->
                _tagClaimError.value = err.localizedMessage ?: "Не удалось занять тег"
            }
        }
    }

    fun updateSubscriptionPerks(
        displayName: String,
        nickColorHex: String,
        badgeKey: String,
        onSaved: () -> Unit = {}
    ) {
        viewModelScope.launch {
            val res = repository.updateSubscriptionPerks(
                userId = currentUserId,
                displayName = displayName,
                nickColorHex = nickColorHex,
                badgeKey = badgeKey
            )
            res.onSuccess {
                _statusMessage.value = "Оформление профиля сохранено"
                onSaved()
            }.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "Не удалось сохранить настройки профиля"
            }
        }
    }

    fun adminLookupByTag(rawHandle: String) {
        viewModelScope.launch {
            _adminLookupState.value = UiState.Loading
            val res = repository.lookupUserByHandle(rawHandle)
            _adminLookupState.value = res.fold(
                onSuccess = { UiState.Success(it) },
                onFailure = { UiState.Error(it.localizedMessage ?: "Пользователь не найден") }
            )
        }
    }

    fun adminSetSubscriptionByTag(rawHandle: String, grant: Boolean) {
        if (_isAdminUpdating.value) return
        viewModelScope.launch {
            _isAdminUpdating.value = true
            val res = repository.adminSetSubscriptionByHandle(rawHandle, grant)
            _isAdminUpdating.value = false
            res.onSuccess { updated ->
                _adminLookupState.value = UiState.Success(updated)
                _statusMessage.value = if (grant) {
                    "Подписка выдана для @${updated.handle}"
                } else {
                    "Подписка отозвана у @${updated.handle}"
                }
            }.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "Ошибка выдачи подписки"
            }
        }
    }

    fun createGroupRoom(
        title: String,
        inviteHandles: List<String> = emptyList(),
        onSuccess: (String) -> Unit = {}
    ) {
        viewModelScope.launch {
            val res = repository.createGroupRoom(currentUserId, title, inviteHandles)
            res.onSuccess { chatId ->
                selectChat(chatId)
                onSuccess(chatId)
            }.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "Не удалось создать группу"
            }
        }
    }

    fun inviteMemberByTag(room: ChatRoom, rawHandle: String, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            val res = repository.addMemberToGroupByHandle(room, rawHandle)
            res.onSuccess { member ->
                _statusMessage.value = "@${member.handle} добавлен(а) в группу"
                onSuccess()
            }.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "Не удалось добавить участника"
            }
        }
    }

    fun removeMemberFromGroup(room: ChatRoom, targetUid: String) {
        viewModelScope.launch {
            val res = repository.removeMemberFromGroup(room, targetUid)
            res.onSuccess {
                _statusMessage.value = "Участник удалён из группы"
            }.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "Не удалось удалить участника"
            }
        }
    }

    fun joinByCode(codeOrTag: String, onSuccess: (String) -> Unit = {}) {
        viewModelScope.launch {
            val name = myProfile.value?.displayName?.ifBlank { currentUserName } ?: currentUserName
            val res = repository.joinByCode(currentUserId, codeOrTag, name)
            res.onSuccess { chatId ->
                selectChat(chatId)
                onSuccess(chatId)
            }.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "Не удалось открыть чат"
            }
        }
    }

    private fun senderMeta(): Triple<String, String, String> {
        val p = myProfile.value
        val activeSub = isAdmin || (p?.subscribed == true)
        val handle = p?.handle.orEmpty()
        val color = if (activeSub) p?.nickColorHex.orEmpty() else ""
        val badge = if (activeSub) p?.badgeKey.orEmpty() else ""
        return Triple(handle, color, badge)
    }

    fun sendTextMessage(room: ChatRoom, text: String) {
        viewModelScope.launch {
            val name = myProfile.value?.displayName?.ifBlank { currentUserName } ?: currentUserName
            val (handle, colorHex, badgeKey) = senderMeta()
            val res = repository.sendTextMessage(
                room = room,
                senderId = currentUserId,
                senderName = name,
                senderHandle = handle,
                senderColorHex = colorHex,
                senderBadgeKey = badgeKey,
                text = text
            )
            res.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "Не удалось отправить сообщение"
            }
        }
    }

    fun shareRecipeToRoom(room: ChatRoom, recipeId: String, recipeTitle: String, onSent: () -> Unit = {}) {
        viewModelScope.launch {
            val name = myProfile.value?.displayName?.ifBlank { currentUserName } ?: currentUserName
            val (handle, colorHex, badgeKey) = senderMeta()
            val res = repository.sendRecipeShareMessage(
                room = room,
                senderId = currentUserId,
                senderName = name,
                senderHandle = handle,
                senderColorHex = colorHex,
                senderBadgeKey = badgeKey,
                recipeId = recipeId,
                recipeTitle = recipeTitle
            )
            res.onSuccess {
                _statusMessage.value = "Рецепт отправлен в чат «${room.title}»"
                onSent()
            }.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "Не удалось отправить рецепт"
            }
        }
    }

    fun startVoiceRecording() {
        if (_voiceRecordingState.value.isRecording || _isSendingMedia.value) return
        voicePlayer.stop()
        _activeVideoMessageId.value = null

        val started = voiceRecorder.start()
        if (!started) {
            _statusMessage.value = "Не удалось запустить запись с микрофона"
            return
        }

        _voiceRecordingState.value = VoiceRecordingUiState(
            isRecording = true,
            elapsedSec = 0,
            liveWaveform = listOf(18)
        )
        voiceTickerJob?.cancel()
        voiceTickerJob = viewModelScope.launch {
            val startMs = System.currentTimeMillis()
            while (_voiceRecordingState.value.isRecording) {
                delay(120L)
                val sec = ((System.currentTimeMillis() - startMs) / 1000L).toInt().coerceAtMost(45)
                val amp = voiceRecorder.pollAmplitude()
                val nextWave = (_voiceRecordingState.value.liveWaveform + amp).takeLast(28)
                _voiceRecordingState.value = VoiceRecordingUiState(
                    isRecording = true,
                    elapsedSec = sec,
                    liveWaveform = nextWave
                )
                if (sec >= 45) {
                    break
                }
            }
        }
    }

    fun stopAndSendVoiceRecording(room: ChatRoom) {
        if (!_voiceRecordingState.value.isRecording) return
        voiceTickerJob?.cancel()
        _voiceRecordingState.value = VoiceRecordingUiState()

        val result = voiceRecorder.stop()
        if (result == null) {
            _statusMessage.value = "Запись слишком короткая"
            return
        }

        viewModelScope.launch {
            _isSendingMedia.value = true
            val name = myProfile.value?.displayName?.ifBlank { currentUserName } ?: currentUserName
            val (handle, colorHex, badgeKey) = senderMeta()
            val res = repository.sendVoiceMessage(
                context = appContext,
                room = room,
                senderId = currentUserId,
                senderName = name,
                senderHandle = handle,
                senderColorHex = colorHex,
                senderBadgeKey = badgeKey,
                audioFile = result.file,
                durationSec = result.durationSec,
                waveform = result.waveform
            )
            _isSendingMedia.value = false
            res.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "Не удалось отправить голосовое"
            }
        }
    }

    fun cancelVoiceRecording() {
        voiceTickerJob?.cancel()
        voiceRecorder.cancel()
        _voiceRecordingState.value = VoiceRecordingUiState()
    }

    fun sendVideoCircle(room: ChatRoom, videoFile: File, durationSec: Int) {
        viewModelScope.launch {
            _isSendingMedia.value = true
            val name = myProfile.value?.displayName?.ifBlank { currentUserName } ?: currentUserName
            val (handle, colorHex, badgeKey) = senderMeta()
            val res = repository.sendVideoCircleMessage(
                context = appContext,
                room = room,
                senderId = currentUserId,
                senderName = name,
                senderHandle = handle,
                senderColorHex = colorHex,
                senderBadgeKey = badgeKey,
                videoFile = videoFile,
                durationSec = durationSec
            )
            _isSendingMedia.value = false
            res.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "Не удалось отправить видеокружок"
            }
        }
    }

    fun ensureMediaCached(message: ChatMessage) {
        if (message.messageType != ChatMessageType.VOICE &&
            message.messageType != ChatMessageType.VIDEO_CIRCLE
        ) return
        if (_mediaFiles.value.containsKey(message.id) || message.id in _loadingMediaIds.value) return

        viewModelScope.launch(Dispatchers.IO) {
            _loadingMediaIds.value = _loadingMediaIds.value + message.id
            try {
                val file = repository.resolveMediaFile(appContext, message, currentUserId)
                if (file != null) {
                    _mediaFiles.value = _mediaFiles.value + (message.id to file)
                }
            } finally {
                _loadingMediaIds.value = _loadingMediaIds.value - message.id
            }
        }
    }

    fun toggleVoicePlayback(message: ChatMessage) {
        _activeVideoMessageId.value = null
        val cached = _mediaFiles.value[message.id]
        if (cached != null && cached.exists()) {
            voicePlayer.togglePlay(message.id, cached)
            return
        }
        viewModelScope.launch {
            _loadingMediaIds.value = _loadingMediaIds.value + message.id
            val file = repository.resolveMediaFile(appContext, message, currentUserId)
            _loadingMediaIds.value = _loadingMediaIds.value - message.id
            if (file != null && file.exists()) {
                _mediaFiles.value = _mediaFiles.value + (message.id to file)
                voicePlayer.togglePlay(message.id, file)
            } else {
                _statusMessage.value = "Аудио ещё загружается или недоступно"
            }
        }
    }

    fun toggleVideoCirclePlayback(message: ChatMessage) {
        voicePlayer.stop()
        if (_activeVideoMessageId.value == message.id) {
            _activeVideoMessageId.value = null
            return
        }
        val cached = _mediaFiles.value[message.id]
        if (cached != null && cached.exists()) {
            _activeVideoMessageId.value = message.id
            return
        }
        viewModelScope.launch {
            _loadingMediaIds.value = _loadingMediaIds.value + message.id
            val file = repository.resolveMediaFile(appContext, message, currentUserId)
            _loadingMediaIds.value = _loadingMediaIds.value - message.id
            if (file != null && file.exists()) {
                _mediaFiles.value = _mediaFiles.value + (message.id to file)
                _activeVideoMessageId.value = message.id
            } else {
                _statusMessage.value = "Видеокружок ещё загружается"
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        voiceTickerJob?.cancel()
        voiceRecorder.cancel()
        voicePlayer.stop()
    }
}
