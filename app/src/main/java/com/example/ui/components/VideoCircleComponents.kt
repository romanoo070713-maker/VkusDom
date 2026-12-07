package com.example.ui.components

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Matrix
import android.graphics.SurfaceTexture
import android.media.MediaMetadataRetriever
import android.media.MediaPlayer
import android.util.Log
import android.view.Surface
import android.view.TextureView
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.video.FallbackStrategy
import androidx.camera.video.FileOutputOptions
import androidx.camera.video.Quality
import androidx.camera.video.QualitySelector
import androidx.camera.video.Recorder
import androidx.camera.video.Recording
import androidx.camera.video.VideoCapture
import androidx.camera.video.VideoRecordEvent
import androidx.camera.view.PreviewView
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Cameraswitch
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.FiberManualRecord
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.ui.i18n.LocalAppStrings
import com.example.ui.theme.AzureSecondary
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.JetBrainsMonoFontFamily
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.io.File

const val MAX_VIDEO_CIRCLE_SECONDS = 15

/**
 * Interactive Circular Video Note ("видео кружок") recorder modal using CameraX VideoCapture.
 */
@SuppressLint("MissingPermission")
@Composable
fun VideoCircleRecorderOverlay(
    onCancel: () -> Unit,
    onVideoRecorded: (File, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val strings = LocalAppStrings.current

    var useFrontCamera by remember { mutableStateOf(true) }
    var isRecording by remember { mutableStateOf(false) }
    var isFinalizing by remember { mutableStateOf(false) }
    var elapsedSeconds by remember { mutableIntStateOf(0) }
    var progress by remember { mutableFloatStateOf(0f) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    var videoCapture by remember { mutableStateOf<VideoCapture<Recorder>?>(null) }
    var activeRecording by remember { mutableStateOf<Recording?>(null) }
    var pendingFile by remember { mutableStateOf<File?>(null) }

    val previewView = remember {
        PreviewView(context).apply {
            scaleType = PreviewView.ScaleType.FILL_CENTER
            implementationMode = PreviewView.ImplementationMode.COMPATIBLE
        }
    }

    LaunchedEffect(useFrontCamera) {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(context)
        cameraProviderFuture.addListener({
            try {
                val cameraProvider = cameraProviderFuture.get()
                val preview = Preview.Builder().build().apply {
                    surfaceProvider = previewView.surfaceProvider
                }
                val qualitySelector = QualitySelector.fromOrderedList(
                    listOf(Quality.LOWEST, Quality.SD, Quality.HD),
                    FallbackStrategy.lowerQualityOrHigherThan(Quality.LOWEST)
                )
                val recorder = Recorder.Builder()
                    .setQualitySelector(qualitySelector)
                    .setTargetVideoEncodingBitRate(320_000)
                    .build()
                val vc = VideoCapture.withOutput(recorder)

                val selector = if (useFrontCamera) {
                    if (cameraProvider.hasCamera(CameraSelector.DEFAULT_FRONT_CAMERA)) {
                        CameraSelector.DEFAULT_FRONT_CAMERA
                    } else {
                        CameraSelector.DEFAULT_BACK_CAMERA
                    }
                } else {
                    if (cameraProvider.hasCamera(CameraSelector.DEFAULT_BACK_CAMERA)) {
                        CameraSelector.DEFAULT_BACK_CAMERA
                    } else {
                        CameraSelector.DEFAULT_FRONT_CAMERA
                    }
                }

                cameraProvider.unbindAll()
                cameraProvider.bindToLifecycle(lifecycleOwner, selector, preview, vc)
                videoCapture = vc
                errorMessage = null
            } catch (e: Exception) {
                Log.e("VideoCircleRec", "CameraX bind error: ${e.message}")
                errorMessage = strings.chatCameraUnavailable
            }
        }, ContextCompat.getMainExecutor(context))
    }

    LaunchedEffect(isRecording) {
        if (isRecording) {
            val start = System.currentTimeMillis()
            while (isRecording) {
                val elapsedMs = System.currentTimeMillis() - start
                elapsedSeconds = ((elapsedMs / 1000L).toInt()).coerceIn(0, MAX_VIDEO_CIRCLE_SECONDS)
                progress = (elapsedMs.toFloat() / (MAX_VIDEO_CIRCLE_SECONDS * 1000f)).coerceIn(0f, 1f)
                if (elapsedMs >= MAX_VIDEO_CIRCLE_SECONDS * 1000L) {
                    isFinalizing = true
                    isRecording = false
                    activeRecording?.stop()
                    break
                }
                delay(50L)
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            try {
                activeRecording?.stop()
            } catch (_: Exception) {
            }
        }
    }

    val startRecording = {
        val vc = videoCapture
        if (vc != null && !isRecording && !isFinalizing) {
            val outFile = File(context.cacheDir, "vcircle_${System.currentTimeMillis()}.mp4")
            pendingFile = outFile
            elapsedSeconds = 0
            progress = 0f
            errorMessage = null

            val hasAudio = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.RECORD_AUDIO
            ) == PackageManager.PERMISSION_GRANTED

            val outputOptions = FileOutputOptions.Builder(outFile).build()
            val pending = vc.output
                .prepareRecording(context, outputOptions)
                .let { prep -> if (hasAudio) prep.withAudioEnabled() else prep }

            val recStartMs = System.currentTimeMillis()
            isRecording = true
            activeRecording = pending.start(ContextCompat.getMainExecutor(context)) { event ->
                when (event) {
                    is VideoRecordEvent.Finalize -> {
                        isRecording = false
                        isFinalizing = false
                        activeRecording = null
                        val dur = (((System.currentTimeMillis() - recStartMs) + 400L) / 1000L)
                            .toInt()
                            .coerceIn(1, MAX_VIDEO_CIRCLE_SECONDS)
                        if (!event.hasError() && outFile.exists() && outFile.length() > 1024L) {
                            onVideoRecorded(outFile, dur)
                        } else {
                            outFile.delete()
                            errorMessage = strings.chatRecordTooShort
                        }
                    }
                    else -> Unit
                }
            }
        }
    }

    val stopAndSend = {
        if (isRecording && !isFinalizing) {
            isFinalizing = true
            isRecording = false
            activeRecording?.stop()
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.72f))
            .clickable(enabled = false) {},
        contentAlignment = Alignment.Center
    ) {
        BlurRevealContainer {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp),
                modifier = Modifier.padding(24.dp)
            ) {
                Text(
                    text = if (isRecording) {
                        "${strings.chatRecordingVideo} · 0:${elapsedSeconds.toString().padStart(2, '0')} / 0:$MAX_VIDEO_CIRCLE_SECONDS"
                    } else {
                        strings.chatVideoCircleHint
                    },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )

                // Circular Preview + Recording Progress Ring
                Box(
                    modifier = Modifier.size(258.dp),
                    contentAlignment = Alignment.Center
                ) {
                    val animProgress by animateFloatAsState(
                        targetValue = if (isRecording) progress else 0f,
                        animationSpec = tween(durationMillis = 70),
                        label = "circle_rec_ring"
                    )
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawCircle(
                            color = Color.White.copy(alpha = 0.22f),
                            style = Stroke(width = 6.dp.toPx())
                        )
                        if (animProgress > 0f) {
                            drawArc(
                                brush = Brush.sweepGradient(
                                    listOf(EmeraldPrimary, AzureSecondary, EmeraldPrimary)
                                ),
                                startAngle = -90f,
                                sweepAngle = 360f * animProgress,
                                useCenter = false,
                                style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round)
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(236.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF101319))
                    ) {
                        AndroidView(
                            factory = { previewView },
                            modifier = Modifier.fillMaxSize()
                        )
                        if (isFinalizing) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color.Black.copy(alpha = 0.45f)),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(color = Color.White)
                            }
                        }
                    }
                }

                if (errorMessage != null) {
                    Text(
                        text = errorMessage ?: "",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFFF6B6B)
                    )
                }

                // Controls Row: Cancel | Record/Stop | Flip Camera
                Row(
                    horizontalArrangement = Arrangement.spacedBy(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FrostedGlassButton(
                        onClick = {
                            if (isRecording) {
                                activeRecording?.stop()
                                pendingFile?.delete()
                            }
                            onCancel()
                        },
                        shape = CircleShape,
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier
                            .size(54.dp)
                            .testTag("video_circle_cancel")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = strings.close,
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    FrostedGlassButton(
                        onClick = {
                            if (isRecording) stopAndSend() else startRecording()
                        },
                        enabled = !isFinalizing && videoCapture != null,
                        isAccent = true,
                        shape = CircleShape,
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier
                            .size(74.dp)
                            .testTag("video_circle_record_toggle")
                    ) {
                        Icon(
                            imageVector = if (isRecording) Icons.Rounded.Stop else Icons.Rounded.FiberManualRecord,
                            contentDescription = if (isRecording) strings.chatSend else strings.chatRecordVideo,
                            tint = if (isRecording) Color.White else Color(0xFFFF453A),
                            modifier = Modifier.size(34.dp)
                        )
                    }

                    FrostedGlassButton(
                        onClick = { if (!isRecording) useFrontCamera = !useFrontCamera },
                        enabled = !isRecording && !isFinalizing,
                        shape = CircleShape,
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier
                            .size(54.dp)
                            .testTag("video_circle_flip_camera")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Cameraswitch,
                            contentDescription = strings.chatFlipCamera,
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

/**
 * Circular Video Bubble ("видео кружок") using TextureView + MediaPlayer for true CircleShape clipping.
 */
@Composable
fun CircularVideoNotePlayer(
    videoFile: File?,
    isLoadingMedia: Boolean,
    durationSec: Int,
    isActivePlayer: Boolean,
    onRequestPlayToggle: () -> Unit,
    size: Dp = 204.dp,
    modifier: Modifier = Modifier
) {
    var thumbnail by remember(videoFile?.absolutePath) { mutableStateOf<ImageBitmap?>(null) }
    var isMuted by remember { mutableStateOf(false) }
    var playProgress by remember { mutableFloatStateOf(0f) }
    var currentPositionSec by remember { mutableIntStateOf(0) }
    var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }
    var availableTexture by remember { mutableStateOf<SurfaceTexture?>(null) }
    var textureViewRef by remember { mutableStateOf<TextureView?>(null) }

    LaunchedEffect(videoFile?.absolutePath) {
        if (videoFile != null && videoFile.exists()) {
            thumbnail = withContext(Dispatchers.IO) {
                extractFirstVideoFrame(videoFile)
            }
        } else {
            thumbnail = null
        }
    }

    LaunchedEffect(isActivePlayer, videoFile?.absolutePath, availableTexture) {
        val file = videoFile
        val st = availableTexture
        if (!isActivePlayer || file == null || !file.exists() || st == null) {
            try {
                mediaPlayer?.apply {
                    if (isPlaying) stop()
                    release()
                }
            } catch (_: Exception) {
            }
            mediaPlayer = null
            playProgress = 0f
            currentPositionSec = 0
            return@LaunchedEffect
        }

        val player = MediaPlayer()
        try {
            val surface = Surface(st)
            player.setSurface(surface)
            player.setDataSource(file.absolutePath)
            player.isLooping = true
            player.setVolume(if (isMuted) 0f else 1f, if (isMuted) 0f else 1f)
            player.setOnVideoSizeChangedListener { _, vw, vh ->
                textureViewRef?.let { tv ->
                    applyCenterCropMatrix(tv, vw, vh)
                }
            }
            player.prepare()
            player.start()
            mediaPlayer = player

            while (isActivePlayer && mediaPlayer === player) {
                val dur = player.duration.coerceAtLeast(1)
                val pos = player.currentPosition.coerceIn(0, dur)
                playProgress = (pos.toFloat() / dur.toFloat()).coerceIn(0f, 1f)
                currentPositionSec = pos / 1000
                delay(60L)
            }
        } catch (e: Exception) {
            Log.e("VideoCirclePlayer", "Playback error: ${e.message}")
            try {
                player.release()
            } catch (_: Exception) {
            }
            mediaPlayer = null
        }
    }

    LaunchedEffect(isMuted, mediaPlayer) {
        try {
            val vol = if (isMuted) 0f else 1f
            mediaPlayer?.setVolume(vol, vol)
        } catch (_: Exception) {
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            try {
                mediaPlayer?.apply {
                    if (isPlaying) stop()
                    release()
                }
            } catch (_: Exception) {
            }
            mediaPlayer = null
        }
    }

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        // Circular ring outline + progress sweep
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                color = EmeraldPrimary.copy(alpha = 0.25f),
                style = Stroke(width = 3.5.dp.toPx())
            )
            if (isActivePlayer && playProgress > 0f) {
                drawArc(
                    brush = Brush.sweepGradient(listOf(EmeraldPrimary, AzureSecondary, EmeraldPrimary)),
                    startAngle = -90f,
                    sweepAngle = 360f * playProgress,
                    useCenter = false,
                    style = Stroke(width = 3.5.dp.toPx(), cap = StrokeCap.Round)
                )
            }
        }

        Box(
            modifier = Modifier
                .size(size - 10.dp)
                .clip(CircleShape)
                .background(Color(0xFF141821))
                .border(1.dp, Color.White.copy(alpha = 0.16f), CircleShape)
                .clickable(enabled = !isLoadingMedia, onClick = onRequestPlayToggle),
            contentAlignment = Alignment.Center
        ) {
            if (isActivePlayer && videoFile != null) {
                AndroidView(
                    factory = { ctx ->
                        TextureView(ctx).apply {
                            textureViewRef = this
                            surfaceTextureListener = object : TextureView.SurfaceTextureListener {
                                override fun onSurfaceTextureAvailable(
                                    surface: SurfaceTexture,
                                    width: Int,
                                    height: Int
                                ) {
                                    availableTexture = surface
                                }

                                override fun onSurfaceTextureSizeChanged(
                                    surface: SurfaceTexture,
                                    width: Int,
                                    height: Int
                                ) {
                                }

                                override fun onSurfaceTextureDestroyed(surface: SurfaceTexture): Boolean {
                                    availableTexture = null
                                    return true
                                }

                                override fun onSurfaceTextureUpdated(surface: SurfaceTexture) {}
                            }
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                val frame = thumbnail
                if (frame != null) {
                    Image(
                        bitmap = frame,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Icon(
                        imageVector = Icons.Rounded.Videocam,
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.55f),
                        modifier = Modifier.size(38.dp)
                    )
                }
            }

            if (isLoadingMedia) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.45f)),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = Color.White,
                        strokeWidth = 2.5.dp,
                        modifier = Modifier.size(32.dp)
                    )
                }
            } else if (!isActivePlayer) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Color.Black.copy(alpha = 0.48f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }

            // Duration pill at bottom of circle
            val shownSec = if (isActivePlayer) currentPositionSec else durationSec
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 10.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(Color.Black.copy(alpha = 0.56f))
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            ) {
                Text(
                    text = "0:${shownSec.toString().padStart(2, '0')}",
                    fontFamily = JetBrainsMonoFontFamily,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White
                )
            }

            // Sound mute/unmute button when actively playing
            if (isActivePlayer) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                        .size(30.dp)
                        .clip(CircleShape)
                        .background(Color.Black.copy(alpha = 0.55f))
                        .clickable { isMuted = !isMuted },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isMuted) Icons.Rounded.VolumeOff else Icons.Rounded.VolumeUp,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

private fun applyCenterCropMatrix(textureView: TextureView, videoWidth: Int, videoHeight: Int) {
    val viewWidth = textureView.width.toFloat()
    val viewHeight = textureView.height.toFloat()
    if (viewWidth <= 0f || viewHeight <= 0f || videoWidth <= 0 || videoHeight <= 0) return

    val ratioX = viewWidth / videoWidth.toFloat()
    val ratioY = viewHeight / videoHeight.toFloat()
    val maxScale = maxOf(ratioX, ratioY)
    val scaledWidth = videoWidth * maxScale
    val scaledHeight = videoHeight * maxScale
    val dx = (viewWidth - scaledWidth) / 2f
    val dy = (viewHeight - scaledHeight) / 2f

    val matrix = Matrix().apply {
        setScale(scaledWidth / viewWidth, scaledHeight / viewHeight)
        postTranslate(dx, dy)
    }
    textureView.setTransform(matrix)
}

private fun extractFirstVideoFrame(file: File): ImageBitmap? {
    val retriever = MediaMetadataRetriever()
    return try {
        retriever.setDataSource(file.absolutePath)
        val bmp: Bitmap? = retriever.getFrameAtTime(0, MediaMetadataRetriever.OPTION_CLOSEST_SYNC)
        bmp?.asImageBitmap()
    } catch (_: Exception) {
        null
    } finally {
        try {
            retriever.release()
        } catch (_: Exception) {
        }
    }
}
