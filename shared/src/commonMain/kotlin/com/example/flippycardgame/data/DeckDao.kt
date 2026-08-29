package com.example.flippycardgame.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Embedded
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Relation
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow


data class DeckWithCards(
    @Embedded val deck: DeckEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "deckId"
    )
    val cards: List<CardEntity>
)
@Dao
interface DeckDao {
    @Query("SELECT * FROM decks ORDER BY name ASC")
    fun getAllDecks(): Flow<List<DeckEntity>>

    @Transaction
    @Query("SELECT * FROM decks WHERE id = :deckId")
    fun getDeckWithCards(deckId: Long): Flow<DeckWithCards>

    @Delete
    suspend fun delete(deck: DeckEntity)

    @Insert
    suspend fun insert(deck: DeckEntity): Long

    @Query("SELECT * FROM decks")
    suspend fun getAllDecksOnce(): List<DeckEntity>
}