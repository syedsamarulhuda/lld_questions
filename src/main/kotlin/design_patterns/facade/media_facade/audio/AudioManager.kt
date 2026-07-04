package design_patterns.facade.media_facade.audio

import kotlinx.coroutines.delay

class AudioManager {

    suspend fun openMicrophone(): AudioSession {
        println("Microphone opened")
        return AudioSession("audio_001")
    }

    suspend fun record(
        session: AudioSession
    ): AudioResult {
        val startTime = System.currentTimeMillis()
        println("Recording using ${session.id}")
        delay(3000)
        val duration = ((System.currentTimeMillis() - startTime) / 1000).toInt()
        return AudioResult(path = "audio.mp3", durationSeconds = duration)

    }

    suspend fun closeMicrophone(
        session: AudioSession
    ) {
        println("Microphone closed ${session.id}")
    }
}