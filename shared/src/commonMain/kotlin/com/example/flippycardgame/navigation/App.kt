package com.example.flippycardgame.navigation

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.flippycardgame.ui.screens.DecksRoute
import com.example.flippycardgame.ui.screens.GameRoute
import com.example.flippycardgame.ui.screens.ResultsScreen

@Composable
@Preview
fun App() {
    MaterialTheme {
        val backStack = rememberNavBackStack(navConfig, DeckListRoute)

        NavDisplay(
            backStack = backStack,
            onBack = {
                println("Nav: onBack invoked, current stack=${backStack.map { it }}")
                Exception("trace").printStackTrace() // prints full call stack to Logcat
                backStack.removeLastOrNull()
                     },
            entryProvider = entryProvider {
                entry<DeckListRoute> {
                    DecksRoute(
                        onDeckClick = { deck ->
                            println("Nav: clicked deck ${deck.id}, stack before: ${backStack.map { it }}")
                            backStack.add(GameRoute(deck.id))
                            println("Nav stack after: ${backStack.map { it }}")
                        }
                    )
                }
                entry<GameRoute> { route ->
                    GameRoute(
                        deckId = route.deckId,
                        sessionId = route.sessionId,
                        onGameFinished = { score ->
                            backStack.add(ResultsRoute(route.deckId, score))
                        }
                    )
                }
                entry<ResultsRoute> { route ->
                    ResultsScreen(
                        score = route.score,
                        onExit = {
                            backStack.clear()
                            backStack.add(DeckListRoute)
                                 },
                        onPlayAgain = { backStack.add(GameRoute(route.deckId)) }
                    )
                }
            }
        )
    }
}