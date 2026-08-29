package com.example.flippycardgame.data

object AppContainer {
    val database: AppDatabase by lazy { getDatabase() }
    val deckRepository: DeckRepository by lazy {
        DeckRepository(database.deckDao(), database.cardDao())
    }
}