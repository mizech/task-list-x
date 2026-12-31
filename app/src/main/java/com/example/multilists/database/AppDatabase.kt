package com.example.multilists.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [SingleList::class], version = 1)
abstract class AppDatabase: RoomDatabase() {
    abstract fun singleListDao(): SingleListDao
}