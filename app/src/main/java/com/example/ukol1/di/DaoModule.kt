package com.example.ukol1.di

import com.example.ukol1.database.PasswordsDao
import com.example.ukol1.database.PasswordsDatabase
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
    fun provideDao(database: PasswordsDatabase): PasswordsDao {
        return database.passwordsDao()
    }
}