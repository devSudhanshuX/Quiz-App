package com.example.quizappsjetpackcompose.presentation.nav_graph

import android.net.Uri


const val ARG_KEY_QUIZ_NUMBER= "ak_quiz_number"
const val ARG_KEY_QUIZ_CATEGORY= "ak_quiz_category"
const val ARG_KEY_QUIZ_DIFFICULTY= "ak_quiz_difficulty"
const val ARG_KEY_QUIZ_TYPE= "ak_quiz_type"
const val ARG_KEY_SCORE = "ak_score"
const val ARG_KEY_TOTAL_QUESTIONS = "ak_total_questions"


sealed class Routes(val route: String){
    object AuthScreen : Routes(route = "auth_screen")
    object HomeScreen : Routes(route = "home_screen")
    object QuizScreen : Routes(route = "quiz_screen/{$ARG_KEY_QUIZ_NUMBER}/{$ARG_KEY_QUIZ_CATEGORY}/{$ARG_KEY_QUIZ_DIFFICULTY}/{$ARG_KEY_QUIZ_TYPE}"){

        fun passQuizParam(numOfQuizzes: Int , category : String , difficulty: String, type: String): String {
            return "quiz_screen/{$ARG_KEY_QUIZ_NUMBER}/{$ARG_KEY_QUIZ_CATEGORY}/{$ARG_KEY_QUIZ_DIFFICULTY}/{$ARG_KEY_QUIZ_TYPE}"

                .replace(
                    oldValue = "{$ARG_KEY_QUIZ_NUMBER}",
                    newValue =  numOfQuizzes.toString()
                )
                .replace(
                    oldValue = "{$ARG_KEY_QUIZ_CATEGORY}",
                    newValue = Uri.encode(category)

                )
                .replace(
                    oldValue = "{$ARG_KEY_QUIZ_DIFFICULTY}",
                    newValue = Uri.encode(difficulty)
                )
                .replace(
                    oldValue = "{$ARG_KEY_QUIZ_TYPE}",
                    newValue = Uri.encode(type)
                )


        }
    }
    object ScoreScreen : Routes(route = "score_screen/{$ARG_KEY_SCORE}/{$ARG_KEY_TOTAL_QUESTIONS}") {
        fun passScore(score: Int, totalQuestions: Int): String {
            return "score_screen/$score/$totalQuestions"
        }
    }
}
