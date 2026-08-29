package com.example.flippycardgame.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class DeckRepository(
    private val deckDao: DeckDao,
    private val cardDao: CardDao
) {
    fun getDecks(): Flow<List<DeckUiModel>> =
        deckDao.getAllDecks().map { decks ->
            decks.map { deck ->
                DeckUiModel(
                    id = deck.id,
                    name = deck.name,
                    cardCount = 0
                )
            }
        }

    fun getDeckWithCards(deckId: Long): Flow<DeckUiModel> =
        deckDao.getDeckWithCards(deckId).map { it.toUiModel() }

    suspend fun createDeck(name: String, cards: List<String>) {
        val deckId = deckDao.insert(DeckEntity(name = name))
        cardDao.insertAll(
            cards.map { text -> CardEntity(deckId = deckId, text = text) }
        )
    }

    suspend fun addCard(deckId: Long, text: String) {
        cardDao.insertAll(listOf(CardEntity(deckId = deckId, text = text)))
    }

    suspend fun deleteDeck(deck: DeckEntity) {
        deckDao.delete(deck)
    }

    suspend fun getCardTextForDeck(deckId: Long): List<String> {
        return cardDao.getCardsForDeck(deckId).first().map {it.text}
    }
    suspend fun seedIfEmpty() {
        val existingDecks = deckDao.getAllDecksOnce()
        if (existingDecks.isEmpty()) {
            SeedData.decks.forEach { (name, cards) ->
                createDeck(name, cards)
            }
        }
    }
}

private fun DeckWithCards.toUiModel(): DeckUiModel =
    DeckUiModel(
        id = deck.id,
        name = deck.name,
        cardCount = cards.size
    )