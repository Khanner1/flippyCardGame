package com.example.flippycardgame.navigation

import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.SavedStateConfiguration
import kotlinx.serialization.Serializable
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlin.random.Random
import kotlin.uuid.Uuid

@Serializable
data object DeckListRoute: NavKey

@Serializable
data class GameRoute(val deckId: Long, val sessionId: Long = Random.nextLong()): NavKey

@Serializable
data class ResultsRoute(val deckId: Long, val score: Int): NavKey

val navConfig = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(DeckListRoute::class, DeckListRoute.serializer())
            subclass(GameRoute::class, GameRoute.serializer())
            subclass(ResultsRoute::class, ResultsRoute.serializer())
        }
    }
}
