package com.example.aislate.di

import android.content.Context
import androidx.room.Room
import androidx.room.Room.databaseBuilder
import com.example.aislate.data.local.AppDatabase
import com.example.aislate.data.local.dao.ToolDao
import com.example.aislate.data.repository.ToolRepositoryImpl
import com.example.aislate.domain.repository.ToolRepository
import com.example.aislate.domain.usecase.AddToolUseCase
import com.example.aislate.domain.usecase.GetGroupsWithToolsUseCase
import com.example.aislate.domain.usecase.GetToolsInGroupUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "ai_slate.db")
            .build()

    @Provides
    fun provideToolDao(db: AppDatabase): ToolDao = db.toolDao()

    @Provides
    fun provideToolRepository(dao: ToolDao): ToolRepository = ToolRepositoryImpl(dao)

    @Provides
    fun provideGetGroupsUseCase(repository: ToolRepository) = GetGroupsWithToolsUseCase(repository)

    @Provides
    fun provideGetToolsInGroupUseCase(repository: ToolRepository) =
        GetToolsInGroupUseCase(repository)

    @Provides
    fun provideAddToolUseCase(repository: ToolRepository) = AddToolUseCase(repository)
}