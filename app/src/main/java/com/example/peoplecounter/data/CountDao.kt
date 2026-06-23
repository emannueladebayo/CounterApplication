package com.example.peoplecounter.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CountDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCount(count: Count)

    @Delete
    suspend fun deleteCount(count: Count)

    @Query("SELECT * FROM count WHERE id = :id")
    suspend fun getCountById(id: Int): Count?

    @Query("SELECT * FROM count ORDER BY timestamp DESC")
    fun getCounts(): Flow<List<Count>>
}