package com.example.quizappsjetpackcompose.presentation.nav_graph

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.quizappsjetpackcompose.presentation.auth.AuthEvent
import com.example.quizappsjetpackcompose.presentation.auth.AuthScreen
import com.example.quizappsjetpackcompose.presentation.auth.AuthViewModel
import com.example.quizappsjetpackcompose.presentation.home.HomeScreenViewModel
import com.example.quizappsjetpackcompose.presentation.home.component.HomeScreen
import com.example.quizappsjetpackcompose.presentation.quiz.QuizViewModel
import com.example.quizappsjetpackcompose.presentation.quiz.QuizScreen
import com.example.quizappsjetpackcompose.presentation.score.ScoreScreen


@Composable
fun SetNavGraph(){
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()
    val authState by authViewModel.authState.collectAsState()

    LaunchedEffect(authState.isAuthenticated) {
        if (!authState.isAuthenticated) {
            navController.navigate(Routes.AuthScreen.route) {
                popUpTo(0) { inclusive = true }
                launchSingleTop = true
            }
        }
    }

    NavHost(navController = navController, startDestination = Routes.AuthScreen.route){

        composable(route = Routes.AuthScreen.route) {
            LaunchedEffect(authState.isAuthenticated) {
                if (authState.isAuthenticated) {
                    navController.navigate(Routes.HomeScreen.route) {
                        popUpTo(Routes.AuthScreen.route) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            }

            AuthScreen(
                state = authState,
                onEvent = authViewModel::onEvent,
            )
        }

        composable(route = Routes.HomeScreen.route){
            if (!authState.isAuthenticated) {
                return@composable
            }

            val viewModel : HomeScreenViewModel= viewModel()
            val state by viewModel.homeState.collectAsState()
            HomeScreen(
                state = state,
                event = viewModel::onEvent,
                navController = navController,
                onLogout = {
                    authViewModel.onEvent(AuthEvent.SignOut)
                    navController.navigate(Routes.AuthScreen.route) {
                        popUpTo(Routes.HomeScreen.route) { inclusive = true }
                    }
                }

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
            if (!authState.isAuthenticated) {
                return@composable
            }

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
            if (!authState.isAuthenticated) {
                return@composable
            }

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
