package com.example.flippycardgame.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.flippycardgame.data.DeckUiModel
import viewModels.DeckListViewModel

@Composable
fun DecksRoute(
    modifier: Modifier = Modifier,
    viewModel: DeckListViewModel = viewModel {DeckListViewModel() },
    onDeckClick: (DeckUiModel) -> Unit
) {
    val decks by viewModel.decks.collectAsStateWithLifecycle()

    DeckScreen(
        decks = decks,
        onDeckClick = onDeckClick,
        modifier = modifier
    )
}

@Composable
fun DeckScreen(
    decks: List<DeckUiModel>,
    onDeckClick: (DeckUiModel) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.primaryContainer)
            .safeContentPadding()
            .fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(decks, key = { it.id }) { deck ->
            DeckCard(deck = deck, onClick = { onDeckClick(deck) } )
        }
    }
}

@Composable
private fun DeckCard(
    deck: DeckUiModel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(180.dp)
    ) {

        Column (
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = deck.name,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview
@Composable
private fun DeckScreenPreview() {
    DeckScreen(
        decks = listOf(
            DeckUiModel(id = 1, name = "Animals", cardCount = 20),
            DeckUiModel(id = 2, name = "Countries & Capitals", cardCount = 35),
            DeckUiModel(id = 3, name = "Multiplication Tables", cardCount = 12),
            DeckUiModel(id = 4, name = "Haircuts", cardCount = 50),
        ),
        onDeckClick = {}
    )
}