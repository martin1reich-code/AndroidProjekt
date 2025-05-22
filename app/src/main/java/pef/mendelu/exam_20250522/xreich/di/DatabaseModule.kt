package cz.mendelu.pef.di

import android.content.Context
import cz.mendelu.pef.database.KnowledgesDatabase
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
    fun provideDatabase(@ApplicationContext context: Context): KnowledgesDatabase {
        return KnowledgesDatabase.getDatabase(context)
    }

}