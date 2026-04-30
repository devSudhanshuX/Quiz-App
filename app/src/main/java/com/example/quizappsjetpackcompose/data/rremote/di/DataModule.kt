package com.example.quizappsjetpackcompose.data.rremote.di

import com.example.quizappsjetpackcompose.data.rremote.QuizApi
import com.example.quizappsjetpackcompose.data.rremote.repository.QuizRepositoryImpl
import com.example.quizappsjetpackcompose.domain.model.repository.QuizRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object DataModule {
    @Provides
    @Singleton
    fun provideQuizApi(): QuizApi {
        return Retrofit.Builder()
            .baseUrl("https://opentdb.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(QuizApi::class.java)

    }
    @Provides
    @Singleton
    fun provideQuizRepository(quizApi: QuizApi): QuizRepository{
        return QuizRepositoryImpl(quizApi)
    }
}