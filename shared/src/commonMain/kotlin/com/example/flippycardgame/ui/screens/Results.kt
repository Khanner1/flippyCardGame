package com.example.flippycardgame.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ResultsScreen(
    modifier: Modifier = Modifier,
    score: Int,
    onExit: () -> Unit,
    onPlayAgain: () -> Unit,
) {
    Column (
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primaryContainer)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(24.dp),
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Time's up!", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.width(8.dp))
        Text("Score: $score", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.width(16.dp))
        Button(onClick = onPlayAgain) { Text("Play Again") }
        Button(onClick = onExit) { Text("Back to Decks") }
    }
}