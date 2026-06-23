package com.example.peoplecounter.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [Count::class],
    version = 1
)
abstract class CountDatabase: RoomDatabase() {
    abstract val dao: CountDao
}