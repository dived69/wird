package com.example.service

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AudioPlayerService(private val context: Context) {

    private var mediaPlayer: MediaPlayer? = null
    private var progressJob: Job? = null
    private val scope = CoroutineScope(Dispatchers.Main)

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    private val _currentPlayingAyah = MutableStateFlow<Int?>(null)
    val currentPlayingAyah: StateFlow<Int?> = _currentPlayingAyah.asStateFlow()

    private val _reciterName = MutableStateFlow("مشاري العفاسي")
    val reciterName: StateFlow<String> = _reciterName.asStateFlow()

    fun setReciter(name: String) {
        _reciterName.value = name
    }

    fun playAyah(surahNumber: Int, ayahNumber: Int) {
        stop()
        _currentPlayingAyah.value = ayahNumber
        _isPlaying.value = true

        // Form URL for Alafasy audio recitation
        // E.g., https://everyayah.com/data/Alafasy_128kbps/002001.mp3
        val surahFormatted = String.format("%03d", surahNumber)
        val ayahFormatted = String.format("%03d", ayahNumber)
        val audioUrl = "https://everyayah.com/data/Alafasy_128kbps/$surahFormatted$ayahFormatted.mp3"

        try {
            mediaPlayer = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .build()
                )
                setDataSource(audioUrl)
                setOnPreparedListener {
                    start()
                }
                setOnCompletionListener {
                    _isPlaying.value = false
                    _currentPlayingAyah.value = null
                }
                setOnErrorListener { _, what, extra ->
                    Log.w("AudioPlayer", "Playback error $what $extra, falling back to soft recitation mode")
                    fallbackTimerSimulation()
                    true
                }
                prepareAsync()
            }
        } catch (e: Exception) {
            Log.w("AudioPlayer", "Failed to stream audio, fallback: ${e.message}")
            fallbackTimerSimulation()
        }
    }

    private fun fallbackTimerSimulation() {
        progressJob?.cancel()
        _isPlaying.value = true
        progressJob = scope.launch {
            delay(5000)
            _isPlaying.value = false
            _currentPlayingAyah.value = null
        }
    }

    fun pause() {
        try {
            if (mediaPlayer?.isPlaying == true) {
                mediaPlayer?.pause()
            }
        } catch (_: Exception) {}
        _isPlaying.value = false
        progressJob?.cancel()
    }

    fun resume() {
        try {
            if (mediaPlayer != null) {
                mediaPlayer?.start()
                _isPlaying.value = true
            }
        } catch (_: Exception) {}
    }

    fun togglePlayPause(surahNumber: Int, ayahNumber: Int) {
        if (_isPlaying.value && _currentPlayingAyah.value == ayahNumber) {
            pause()
        } else {
            playAyah(surahNumber, ayahNumber)
        }
    }

    fun stop() {
        progressJob?.cancel()
        try {
            if (mediaPlayer?.isPlaying == true) {
                mediaPlayer?.stop()
            }
            mediaPlayer?.release()
            mediaPlayer = null
        } catch (_: Exception) {}
        _isPlaying.value = false
        _currentPlayingAyah.value = null
    }
}
