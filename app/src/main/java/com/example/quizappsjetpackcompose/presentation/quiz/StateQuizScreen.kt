package com.example.quizappsjetpackcompose.presentation.quiz

import com.example.quizappsjetpackcompose.data.rremote.dto1.Quiz

data class StateQuizScreen (
    val isLoading: Boolean = false,
    val data : List<Quiz>? = listOf(),
    val error: String = ""

    )