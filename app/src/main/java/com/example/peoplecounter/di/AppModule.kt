package com.example.peoplecounter.di

import android.app.Application
import androidx.room.Room
import com.example.peoplecounter.data.CountDatabase
import com.example.peoplecounter.data.CountRepository
import com.example.peoplecounter.data.CountRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
@Suppress("unused")
object AppModule {
    @Provides
    @Singleton
    fun provideCountDatabase(app: Application): CountDatabase {
        return Room.databaseBuilder(
            app,
            CountDatabase::class.java,
            "count_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideCountRepository(db: CountDatabase): CountRepository {
        return CountRepositoryImpl(db.dao)
    }
}