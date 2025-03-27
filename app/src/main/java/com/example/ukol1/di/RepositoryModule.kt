package com.example.ukol1.di

import com.example.ukol1.database.IPasswordRepository
import com.example.ukol1.database.PasswordsDao
import com.example.ukol1.database.PasswordsLoxalREpositryImpl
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
    fun provideRepository(dao: PasswordsDao): IPasswordRepository {
        return PasswordsLoxalREpositryImpl(dao)
    }
}