package com.example.quizappsjetpackcompose.domain.model.repository

import com.example.quizappsjetpackcompose.data.rremote.dto1.Quiz

interface QuizRepository {
    suspend fun getQuizzes(amount: Int, category: Int, difficulty: String, type: String): List<Quiz>

}