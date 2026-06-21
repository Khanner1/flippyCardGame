package com.example.flippycardgame

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform