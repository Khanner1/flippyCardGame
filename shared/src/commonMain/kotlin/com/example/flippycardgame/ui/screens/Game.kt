package com.example.flippycardgame.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.flippycardgame.navigation.GameRoute
import viewModels.GameUiState
import viewModels.GameViewModel

@Composable
fun GameRoute(
    modifier: Modifier = Modifier,
    deckId: Long,
    sessionId: Long,
    viewModel: GameViewModel = viewModel (
        key = sessionId.toString(),
        factory = GameViewModel.factory(deckId)
    ),
    onGameFinished: (score: Int) -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.isGameOver) {
        if (uiState.isGameOver) {
            onGameFinished(uiState.score)
        }
    }

    GameScreen(
        modifier = modifier,
        uiState = uiState,
        onCorrect = viewModel::onCorrect,
        onSkip = viewModel::onSkip,
        onExit = onGameFinished
    )
}

@Composable
fun GameScreen(
    modifier: Modifier = Modifier,
    uiState: GameUiState,
    onCorrect: () -> Unit,
    onSkip: () -> Unit,
    onExit: (score: Int) -> Unit
)
{
    when {
        uiState.isLoading -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = androidx.compose.ui.Alignment.Center
                ) {
                CircularProgressIndicator()
            }
        }

        else -> {
            PlayingContent(
                modifier = modifier,
                uiState = uiState,
                onCorrect = onCorrect,
                onSkip = onSkip
            )
        }
    }
}

@Composable
private fun PlayingContent(
    modifier: Modifier = Modifier,
    uiState: GameUiState,
    onCorrect: () -> Unit,
    onSkip: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primaryContainer)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(24.dp),
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
    ) {
        Row {
            Text(
                text = "Score: ${uiState.score}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.width(15.dp))

            Text(
                text = "00:${uiState.secondsRemaining.toString().padStart(2, '0')}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(3f),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            Text(
                text = uiState.currentWord.orEmpty(),
                fontSize = 48.sp,
                lineHeight = 56.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                modifier = Modifier.padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = onSkip,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB00020))
            ) {
                Text("Skip")
            }

            Button(
                onClick = onCorrect,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
            ) {
                Text("Correct")
            }
        }
    }
}