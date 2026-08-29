package com.example.flippycardgame.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool

actual class SoundPlayer(context: Context) {

    private val soundPool: SoundPool
    private val soundMap: Map<SoundEffect, Int>

    init {
        val attrs = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()

        soundPool = SoundPool.Builder()
            .setMaxStreams(4)
            .setAudioAttributes(attrs)
            .build()

        soundMap = mapOf(

        )
    }

    actual fun play(sound: SoundEffect) {
        val soundId = soundMap[sound] ?: return
        soundPool.play(soundId, 1f, 1f, 0, 0, 1f)
    }

    actual fun release() {
        soundPool.release()
    }
}