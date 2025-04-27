package com.example.ukol2.di

import com.example.ukol2.database.ITripRecordsLocalRepository
import com.example.ukol2.database.TripRecordsDao
import com.example.ukol2.database.TripRecordsLocalRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideRepository(dao: TripRecordsDao): ITripRecordsLocalRepository {
        return TripRecordsLocalRepositoryImpl(dao)
    }
}