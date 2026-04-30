package com.example.quizappsjetpackcompose.presentation.nav_graph

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.quizappsjetpackcompose.presentation.home.HomeScreenViewModel
import com.example.quizappsjetpackcompose.presentation.home.component.HomeScreen
import com.example.quizappsjetpackcompose.presentation.quiz.QuizViewModel
import com.example.quizappsjetpackcompose.presentation.quiz.QuizScreen
import com.example.quizappsjetpackcompose.presentation.score.ScoreScreen


@Composable
fun SetNavGraph(){
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.HomeScreen.route){

        composable(route = Routes.HomeScreen.route){
            val viewModel : HomeScreenViewModel= viewModel()
            val state by viewModel.homeState.collectAsState()
            HomeScreen(
                state = state,
                event = viewModel::onEvent,
                navController = navController

            )
        }
        composable(
            route = Routes.QuizScreen.route,
            arguments = listOf(
                navArgument(ARG_KEY_QUIZ_NUMBER){type= NavType.IntType},
                navArgument(ARG_KEY_QUIZ_CATEGORY){type= NavType.StringType},
                navArgument(ARG_KEY_QUIZ_DIFFICULTY){type= NavType.StringType},
                navArgument(ARG_KEY_QUIZ_TYPE){type= NavType.StringType},

            )
        ){
            val numberOfQuizzes = it.arguments?.getInt(ARG_KEY_QUIZ_NUMBER)
            val category = it.arguments?.getString(ARG_KEY_QUIZ_CATEGORY)?.let(Uri::decode)
            val difficulty = it.arguments?.getString(ARG_KEY_QUIZ_DIFFICULTY)?.let(Uri::decode)
            val type = it.arguments?.getString(ARG_KEY_QUIZ_TYPE)?.let(Uri::decode)

            val quizViewModel : QuizViewModel = hiltViewModel()
            val state by quizViewModel.quizlist.collectAsState()

            QuizScreen(
                numOfQuiz = numberOfQuizzes!!,
                quizCategory = category!!,
                quizDifficulty = difficulty!!,
                quizType = type!!,
                event = quizViewModel :: onEvent,
                state = state,
                onBackClick = { navController.popBackStack() },
                onFinishQuiz = { score, totalQuestions ->
                    navController.navigate(Routes.ScoreScreen.passScore(score, totalQuestions))
                }
                )
        }
        composable(
            route = Routes.ScoreScreen.route,
            arguments = listOf(
                navArgument(ARG_KEY_SCORE) { type = NavType.IntType },
                navArgument(ARG_KEY_TOTAL_QUESTIONS) { type = NavType.IntType },
            )
        ) {
            val score = it.arguments?.getInt(ARG_KEY_SCORE) ?: 0
            val totalQuestions = it.arguments?.getInt(ARG_KEY_TOTAL_QUESTIONS) ?: 0

            ScoreScreen(
                score = score,
                totalQuestions = totalQuestions,
                onPlayAgain = {
                    navController.popBackStack(Routes.HomeScreen.route, inclusive = false)
                }
            )
        }
    }
}
