package com.example.quizappsjetpackcompose.presentation.home.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview

import androidx.navigation.NavController

import com.example.quizappsjetpackcompose.presentation.common1.AppDropDownMenu
import com.example.quizappsjetpackcompose.presentation.common1.ButtonBox
import com.example.quizappsjetpackcompose.ui.theme.Constants
import com.example.quizappsjetpackcompose.ui.theme.Constants.difficulty
import com.example.quizappsjetpackcompose.ui.theme.Dimens.MediumPadding
import com.example.quizappsjetpackcompose.ui.theme.Dimens.MediumSpacerHeight
import com.example.quizappsjetpackcompose.R
import com.example.quizappsjetpackcompose.presentation.home.EventHomeScreen
import com.example.quizappsjetpackcompose.presentation.home.StateHomeScreen
import com.example.quizappsjetpackcompose.presentation.nav_graph.Routes
import com.example.quizappsjetpackcompose.ui.theme.Dimens.SmallSpacerHeight

@Preview
@Composable
fun PrevHome(){
    HomeScreen(
        state = StateHomeScreen(),
        event = {},
        navController = NavController(LocalContext.current)
    )
}


@Composable
fun HomeScreen(
    state: StateHomeScreen,
    event :(EventHomeScreen)-> Unit,
    navController: NavController,
    onLogout: () -> Unit = {},
) {

    Column(
        modifier = Modifier.fillMaxSize()
            .background(colorResource(R.color.Blackish))
            .verticalScroll(rememberScrollState()),
    ) {
        HomeHeader(onLogout = onLogout)

        Spacer(modifier = Modifier.height(SmallSpacerHeight))
        AppDropDownMenu(
            menuName = "Number of Questions:",
            menulist = Constants.numberAsString,
            text = state.numberOfQuiz.toString(),
            onDropDownClick = { event(EventHomeScreen.SetNumberOfQuizzes(it.toInt())) })

        Spacer(modifier = Modifier.height(SmallSpacerHeight))
        AppDropDownMenu(
            menuName = "Select Category:",
            menulist = Constants.categories,
            text = state.category,
            onDropDownClick = { event(EventHomeScreen.SetQuizCategory(it)) })

        Spacer(modifier = Modifier.height(SmallSpacerHeight))
        AppDropDownMenu(
            menuName = "Select Difficulty:",
            menulist = difficulty,
            text = state.difficulty,
            onDropDownClick = { event(EventHomeScreen.SetQuizDifficulty(it)) })

        Spacer(modifier = Modifier.height(SmallSpacerHeight))
        AppDropDownMenu(
            menuName = "Select Type:",
            menulist = Constants.type,
            text = state.type,
            onDropDownClick = { event(EventHomeScreen.SetQuizType(it)) })

        Spacer(modifier = Modifier.height(MediumSpacerHeight))

        ButtonBox(
            text = "Generate Quiz", padding = MediumPadding,
            onButtonClick = {

                navController.navigate(
                    route = Routes.QuizScreen.passQuizParam(state.numberOfQuiz, state.category, state.difficulty, state.type)
                )
            },
        )

    }
}


