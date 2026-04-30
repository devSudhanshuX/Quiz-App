package com.example.quizappsjetpackcompose.domain.model.di

import com.example.quizappsjetpackcompose.data.rremote.QuizApi
import com.example.quizappsjetpackcompose.data.rremote.repository.QuizRepositoryImpl
import com.example.quizappsjetpackcompose.domain.model.repository.QuizRepository
import com.example.quizappsjetpackcompose.domain.model.usecases.GetQuizzesUseCases
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent ::class)
@Module

object DomainModule {
    @Provides
    @Singleton
    fun provideGetQuizzesUseCases(quizRepository: QuizRepository): GetQuizzesUseCases {
        return GetQuizzesUseCases(quizRepository)



    }
}