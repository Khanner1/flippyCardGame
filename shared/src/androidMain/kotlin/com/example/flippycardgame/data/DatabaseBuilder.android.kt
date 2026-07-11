package com.example.flippycardgame.data

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase

actual fun getDatabaseBuilder(): RoomDatabase.Builder<AppDatabase> {
    val appContext: Context = AppContextProvider.context
    val dbFile = appContext.getDatabasePath("flippy.db")
    return Room.databaseBuilder(appContext, dbFile.absolutePath)
}