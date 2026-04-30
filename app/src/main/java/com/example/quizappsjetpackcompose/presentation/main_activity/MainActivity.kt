package com.example.quizappsjetpackcompose.presentation.main_activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.quizappsjetpackcompose.R
import androidx.compose.ui.res.colorResource
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.quizappsjetpackcompose.presentation.home.HomeScreenViewModel
import com.example.quizappsjetpackcompose.presentation.home.component.HomeScreen
import com.example.quizappsjetpackcompose.presentation.nav_graph.SetNavGraph
import com.example.quizappsjetpackcompose.ui.theme.QuizappsjetpackcomposeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        enableEdgeToEdge()
        setContent {
            QuizappsjetpackcomposeTheme {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(color = colorResource(id = R.color.Blackish)),
                    contentAlignment = Alignment.Center
                ){
                    SetNavGraph()

//                    val viewModel : HomeScreenViewModel= hiltViewModel()
//                    val state by viewModel.homeState.collectAsState()
//                    HomeScreen(
//                        state = state,
//                        event = viewModel::onEvent
//                        //navController = navController
//
//                    )

                }


            }


        }
    }
}


