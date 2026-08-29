package com.example.flippycardgame.audio

enum class SoundEffect {
    CORRECT, WRONG, STREAK_3
}

expect class SoundPlayer {
    fun play(sound: SoundEffect)
    fun release()
}