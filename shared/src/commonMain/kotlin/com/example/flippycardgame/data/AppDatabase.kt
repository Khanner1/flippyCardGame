package com.example.flippycardgame.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [DeckEntity::class, CardEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun deckDao(): DeckDao
    abstract fun cardDao(): CardDao
}