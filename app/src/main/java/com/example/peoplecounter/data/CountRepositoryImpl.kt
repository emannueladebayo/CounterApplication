package com.example.peoplecounter.data

import kotlinx.coroutines.flow.Flow

class CountRepositoryImpl(
    private val dao: CountDao
) : CountRepository {
    override suspend fun insertCount(count: Count) {
        dao.insertCount(count)
    }

    override suspend fun deleteCount(count: Count) {
        dao.deleteCount(count)
    }

    override suspend fun getCountById(id: Int): Count? {
        return dao.getCountById(id)
    }

    override fun getCounts(): Flow<List<Count>> {
        return dao.getCounts()
    }
}