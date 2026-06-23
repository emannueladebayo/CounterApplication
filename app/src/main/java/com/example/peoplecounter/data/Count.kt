package com.example.peoplecounter.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Count(
    @PrimaryKey val id: Int? = null,
    val name: String,
    val value: Int,
    val timestamp: Long
)