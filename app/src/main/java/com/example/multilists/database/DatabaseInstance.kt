package com.example.multilists.database

import android.content.Context
import androidx.room.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import org.koin.android.ext.koin.androidContext

class DatabaseInstance {
    companion object {
        fun getAppDatabase(androidContext: Context): AppDatabase {
            return Room.databaseBuilder<AppDatabase>(androidContext, "db_name")
                .setDriver(AndroidSQLiteDriver())
                .build()
        }
    }
}