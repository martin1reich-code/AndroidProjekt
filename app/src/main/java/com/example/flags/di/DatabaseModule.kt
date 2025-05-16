package cz.mendelu.pef.test10_4.di

import android.content.Context
import cz.mendelu.pef.test10_4.database.FlagsDatabase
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
    fun provideDatabase(@ApplicationContext context: Context): FlagsDatabase {
        return FlagsDatabase.getDatabase(context)
    }
}