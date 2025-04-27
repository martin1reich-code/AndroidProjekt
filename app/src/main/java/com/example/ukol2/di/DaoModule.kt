package com.example.ukol2.di

import com.example.ukol2.database.TripRecordsDao
import com.example.ukol2.database.TripRecordsDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DaoModule {

    @Provides
    @Singleton
    fun provideDao(database: TripRecordsDatabase): TripRecordsDao {
        return database.tasksDao()
    }
}