package com.example.multilists.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class SingleList(
    @PrimaryKey(autoGenerate = true)
    val lid: Int = 0,
    val title: String,
    val description: String
)