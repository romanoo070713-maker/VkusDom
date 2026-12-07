package com.example.data.media

import android.content.Context
import android.media.MediaPlayer
import android.media.MediaRecorder
import android.os.Build
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File
import kotlin.math.roundToInt
import kotlin.math.sqrt

data class VoiceRecordingResult(
    val file: File,
    val durationSec: Int,
    val waveform: List<Int>
)

class VoiceNoteRecorder(private val context: Context) {
    private var recorder: MediaRecorder? = null
    private var outputFile: File? = null
    private var startTimeMs: Long = 0L
    private val collectedSamples = mutableListOf<Int>()

    fun start(): Boolean {
        releaseInternal(deleteFile = true)
        val targetFile = File(context.cacheDir, "voice_${System.currentTimeMillis()}.m4a")
        return try {
            val instance = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                MediaRecorder(context)
            } else {
                @Suppress("DEPRECATION")
                MediaRecorder()
            }
            instance.apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
                setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
                setAudioSamplingRate(16_000)
                setAudioEncodingBitRate(24_000)
                setAudioChannels(1)
                setMaxDuration(45_000)
                setOutputFile(targetFile.absolutePath)
                prepare()
                start()
            }
            recorder = instance
            outputFile = targetFile
            startTimeMs = System.currentTimeMillis()
            collectedSamples.clear()
            true
        } catch (e: Exception) {
            Log.e("VoiceRecorder", "Failed to start MediaRecorder: ${e.message}")
            targetFile.delete()
            releaseInternal(deleteFile = true)
            false
        }
    }

    fun pollAmplitude(): Int {
        val raw = try {
            recorder?.maxAmplitude ?: 0
        } catch (_: Exception) {
            0
        }
        val normalized = ((sqrt(raw.toDouble().coerceAtLeast(0.0)) / 181.0) * 100.0)
            .roundToInt()
            .coerceIn(10, 100)
        collectedSamples.add(normalized)
        return normalized
    }

    fun stop(): VoiceRecordingResult? {
        val rec = recorder ?: return null
        val file = outputFile
        val elapsedSec = (((System.currentTimeMillis() - startTimeMs) + 400L) / 1000L)
            .toInt()
            .coerceIn(1, 60)

        return try {
            rec.stop()
            rec.release()
            recorder = null
            outputFile = null
            if (file != null && file.exists() && file.length() > 256L) {
                val compressedWave = downsampleWaveform(collectedSamples, targetBars = 28)
                VoiceRecordingResult(
                    file = file,
                    durationSec = elapsedSec,
                    waveform = compressedWave
                )
            } else {
                file?.delete()
                null
            }
        } catch (e: Exception) {
            Log.w("VoiceRecorder", "Stop ignored (too short or error): ${e.message}")
            try {
                rec.release()
            } catch (_: Exception) {
            }
            recorder = null
            file?.delete()
            outputFile = null
            null
        }
    }

    fun cancel() {
        releaseInternal(deleteFile = true)
    }

    private fun releaseInternal(deleteFile: Boolean) {
        try {
            recorder?.apply {
                try {
                    stop()
                } catch (_: Exception) {
                }
                release()
            }
        } catch (_: Exception) {
        }
        recorder = null
        if (deleteFile) {
            outputFile?.delete()
        }
        outputFile = null
        collectedSamples.clear()
    }

    private fun downsampleWaveform(samples: List<Int>, targetBars: Int): List<Int> {
        if (samples.isEmpty()) return List(targetBars) { 28 }
        if (samples.size <= targetBars) {
            val out = samples.toMutableList()
            while (out.size < targetBars) {
                out.add(samples[out.size % samples.size])
            }
            return out
        }
        val step = samples.size.toFloat() / targetBars.toFloat()
        return List(targetBars) { i ->
            val start = (i * step).toInt().coerceIn(0, samples.lastIndex)
            val end = (((i + 1) * step).toInt()).coerceIn(start + 1, samples.size)
            val slice = samples.subList(start, end)
            slice.maxOrNull()?.coerceIn(10, 100) ?: 28
        }
    }
}

data class VoicePlaybackState(
    val activeMessageId: String? = null,
    val isPlaying: Boolean = false,
    val progress: Float = 0f,
    val currentSec: Int = 0
)

class VoiceNotePlayer(private val scope: CoroutineScope) {
    private var mediaPlayer: MediaPlayer? = null
    private var tickerJob: Job? = null

    private val _state = MutableStateFlow(VoicePlaybackState())
    val state: StateFlow<VoicePlaybackState> = _state.asStateFlow()

    fun togglePlay(messageId: String, audioFile: File) {
        val current = _state.value
        if (current.activeMessageId == messageId && mediaPlayer != null) {
            val mp = mediaPlayer!!
            if (current.isPlaying) {
                mp.pause()
                tickerJob?.cancel()
                _state.value = current.copy(isPlaying = false)
            } else {
                mp.start()
                _state.value = current.copy(isPlaying = true)
                startProgressLoop(messageId, mp)
            }
            return
        }

        stop()
        try {
            val mp = MediaPlayer().apply {
                setDataSource(audioFile.absolutePath)
                prepare()
                start()
            }
            mediaPlayer = mp
            _state.value = VoicePlaybackState(
                activeMessageId = messageId,
                isPlaying = true,
                progress = 0f,
                currentSec = 0
            )
            mp.setOnCompletionListener {
                stop()
            }
            startProgressLoop(messageId, mp)
        } catch (e: Exception) {
            Log.e("VoicePlayer", "Failed to play voice file: ${e.message}")
            stop()
        }
    }

    private fun startProgressLoop(messageId: String, mp: MediaPlayer) {
        tickerJob?.cancel()
        tickerJob = scope.launch(Dispatchers.Main) {
            while (mediaPlayer === mp && mp.isPlaying) {
                val dur = mp.duration.coerceAtLeast(1)
                val pos = mp.currentPosition.coerceIn(0, dur)
                _state.value = VoicePlaybackState(
                    activeMessageId = messageId,
                    isPlaying = true,
                    progress = (pos.toFloat() / dur.toFloat()).coerceIn(0f, 1f),
                    currentSec = pos / 1000
                )
                delay(75L)
            }
        }
    }

    fun stop() {
        tickerJob?.cancel()
        tickerJob = null
        try {
            mediaPlayer?.apply {
                if (isPlaying) stop()
                release()
            }
        } catch (_: Exception) {
        }
        mediaPlayer = null
        _state.value = VoicePlaybackState()
    }
}
