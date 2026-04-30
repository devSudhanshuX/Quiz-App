package com.example.quizappsjetpackcompose.data.rremote.repository

import com.example.quizappsjetpackcompose.data.rremote.QuizApi
import com.example.quizappsjetpackcompose.data.rremote.dto1.Quiz
import com.example.quizappsjetpackcompose.domain.model.repository.QuizRepository

class QuizRepositoryImpl(
    private val quizApi: QuizApi
) : QuizRepository {
    override suspend fun getQuizzes(
        amount: Int,
        category: Int,
        difficulty: String,
        type: String
    ): List<Quiz> {
        val response = quizApi.getQuizzes(amount, category, difficulty, type)

        if (response.response_code != 0) {
            throw IllegalStateException(response.responseCodeMessage())
        }

        return response.results
    }
}

private fun com.example.quizappsjetpackcompose.data.rremote.dto1.QuizResponse.responseCodeMessage(): String {
    return when (response_code) {
        1 -> "No questions found for this selection. Try fewer questions or another category."
        2 -> "The quiz request was invalid. Please try a different selection."
        3 -> "Quiz API token was not found."
        4 -> "Quiz API token is empty."
        5 -> "Too many requests. Please wait a moment and try again."
        else -> "Unable to load questions. Please try again."
    }
}
