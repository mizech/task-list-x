package com.example.multilists.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface SingleListDao {
    @Query("SELECT * FROM singlelist")
    suspend fun getAllLists(): List<SingleList>

    @Insert
    suspend fun insert(singleList: SingleList)
}