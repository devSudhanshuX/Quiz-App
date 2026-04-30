package com.example.quizappsjetpackcompose.presentation.quiz



sealed class EventQuizScreen{
    data class GetQuizzes(val numQuestions: Int, val category: Int, val difficulty: String, val type: String): EventQuizScreen()

}

