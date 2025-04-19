package cz.mendelu.pef.project.di

import android.content.Context
import cz.mendelu.pef.project.database.SongsDatabase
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
    fun provideDatabase(@ApplicationContext context: Context): SongsDatabase {
        return SongsDatabase.getDatabase(context)
    }
}