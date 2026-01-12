package com.alex.yang.alexabtestingcompose.di

import com.alex.yang.alexabtestingcompose.data.repository.ThinkingIndicatorRepositoryImpl
import com.alex.yang.alexabtestingcompose.domain.repository.ThinkingIndicatorRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Created by AlexYang on 2026/1/11.
 *
 *
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class ThinkingIndicatorModule {
    @Binds
    @Singleton
    abstract fun bindThinkingIndicatorRepository(
        impl: ThinkingIndicatorRepositoryImpl
    ): ThinkingIndicatorRepository
}