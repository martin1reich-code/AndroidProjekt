package com.example.ukol1.di

import android.content.Context
import com.example.ukol1.database.PasswordsDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): PasswordsDatabase {
        return PasswordsDatabase.getDatabase(context)
    }
}