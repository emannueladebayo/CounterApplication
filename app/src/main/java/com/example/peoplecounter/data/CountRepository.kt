package com.example.peoplecounter.data

import kotlinx.coroutines.flow.Flow

interface CountRepository {
    suspend fun insertCount(count: Count)
    suspend fun deleteCount(count: Count)
    suspend fun getCountById(id: Int): Count?
    fun getCounts(): Flow<List<Count>>
}