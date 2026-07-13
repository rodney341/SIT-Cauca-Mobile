package com.sdec.sitcaucamobile.di

import android.content.Context
import androidx.room.Room
import com.sdec.sitcaucamobile.data.local.dao.UserDao
import com.sdec.sitcaucamobile.data.local.database.AppDatabase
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
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "sit_cauca.db"
        ).build()

    @Provides
    fun provideUserDao(database: AppDatabase): UserDao =
        database.userDao()
}