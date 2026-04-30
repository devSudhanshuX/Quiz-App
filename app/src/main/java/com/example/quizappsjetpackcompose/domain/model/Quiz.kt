package com.example.quizappsjetpackcompose.data.rremote.dto1

data class Quiz(
    val category: String,
    val correct_answer: String,
    val difficulty: String,
    val incorrect_answers: List<String>,
    val question: String,
    val type: String
)