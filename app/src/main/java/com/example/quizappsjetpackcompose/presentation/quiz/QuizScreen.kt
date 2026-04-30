package com.example.quizappsjetpackcompose.presentation.quiz

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.quizappsjetpackcompose.presentation.common1.QuizAppBar
import com.example.quizappsjetpackcompose.ui.theme.Dimens
import com.example.quizappsjetpackcompose.R
import com.example.quizappsjetpackcompose.presentation.common1.ButtonBox
import com.example.quizappsjetpackcompose.presentation.quiz.components.QuizInterface
import com.example.quizappsjetpackcompose.ui.theme.Constants
import com.example.quizappsjetpackcompose.ui.theme.Dimens.MediumCornerRadius


//@Preview
//@Composable
//fun Prevquiz(){
//    QuizScreen(numOfQuiz = 12, quizCategory = "GK", quizDifficulty = "Easy",
//        quizType = "Multiple Choice", event = {}, state = StateQuizScreen())
//}

@Composable
fun QuizScreen(
    numOfQuiz : Int,
    quizCategory: String,
    quizDifficulty: String,
    quizType: String,
    event : (EventQuizScreen) -> Unit,
    state : StateQuizScreen,
    onBackClick: () -> Unit,
    onFinishQuiz: (score: Int, totalQuestions: Int) -> Unit

    ){
    LaunchedEffect(numOfQuiz, quizCategory, quizDifficulty, quizType) {
        val difficulty = when(quizDifficulty){
            "Medium" -> "medium"
            "Hard" -> "hard"
            else -> "easy"
        }
        val type = when(quizType){
            "Multiple Choice" -> "multiple"
            else -> "boolean"
        }
        val categoryId = Constants.categoriesMap[quizCategory] ?: Constants.categoriesMap.getValue("General Knowledge")
        event(EventQuizScreen.GetQuizzes(numOfQuiz, categoryId, difficulty, type))

    }

    val quizzes = state.data.orEmpty()
    var currentQuestionIndex by remember(quizzes.size) { mutableIntStateOf(0) }
    val quizOptions = remember(quizzes) {
        quizzes.map { quiz ->
            (quiz.incorrect_answers + quiz.correct_answer).shuffled()
        }
    }
    val selectedAnswers = remember(quizzes) {
        mutableStateListOf<Int>().apply {
            repeat(quizzes.size) { add(-1) }
        }
    }
    val currentQuiz = quizzes.getOrNull(currentQuestionIndex)
    val totalQuestions = quizzes.size
    val progress = if (totalQuestions > 0) {
        (currentQuestionIndex + 1).toFloat() / totalQuestions
    } else {
        0f
    }

    fun calculateScore(): Int {
        return quizzes.indices.count { index ->
            val selectedOptionIndex = selectedAnswers.getOrNull(index) ?: -1
            val selectedOption = quizOptions.getOrNull(index)?.getOrNull(selectedOptionIndex)
            selectedOption == quizzes[index].correct_answer
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()

    ) {
        QuizAppBar(quizCategory = quizCategory, onBackClick = onBackClick)
        Column (
            modifier = Modifier
                .padding(Dimens.VerySmallPadding)
                .fillMaxSize()
        ){
            Spacer(modifier = Modifier.height(30.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ){
                Text(
                    text = if (totalQuestions > 0) {
                        "Question ${currentQuestionIndex + 1} of $totalQuestions"
                    } else {
                        "Questions : $numOfQuiz"
                    },
                    color = colorResource(R.color.Splash)
                )
                Text(
                    text = quizDifficulty,
                    color = colorResource(R.color.Splash)
                )
            }
            Spacer(modifier = Modifier.height(Dimens.SmallSpacerHeight))

            Box(
                modifier = Modifier
                    .height(Dimens.VerySmallViewHeight)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(MediumCornerRadius))
                    .background(colorResource(R.color.Blueish)),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progress)
                        .height(Dimens.VerySmallViewHeight)
                        .background(colorResource(R.color.Splash))
                )
            }
            Spacer(modifier = Modifier.height(Dimens.LargeSpacerHeight))

            when {
                state.isLoading -> {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = colorResource(R.color.Splash))
                    }
                }

                state.error.isNotBlank() -> {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = state.error,
                            color = colorResource(R.color.white)
                        )
                    }
                }

                currentQuiz != null -> {
                    QuizInterface(
                        modifier = Modifier.weight(1f),
                        quiz = currentQuiz,
                        options = quizOptions.getOrElse(currentQuestionIndex) { emptyList() },
                        selectedOptionIndex = selectedAnswers[currentQuestionIndex],
                        onOptionSelected = { selectedAnswers[currentQuestionIndex] = it },
                        qNumber = currentQuestionIndex + 1
                    )
                }

                else -> {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No questions found",
                            color = colorResource(R.color.white)
                        )
                    }
                }
            }

            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 25.dp)
                    .navigationBarsPadding(),
            ){
                ButtonBox(
                    text = "Previous",
                    padding = Dimens.SmallPadding,
                    fraction = 0.43f,
                    fontSize = Dimens.SmallTextSize
                ) {
                    if (currentQuestionIndex > 0) {
                        currentQuestionIndex -= 1
                    }
                }
                ButtonBox(
                    text = if (currentQuestionIndex == quizzes.lastIndex) "Finish" else "Next",
                    padding = Dimens.SmallPadding,
                    boarderColor = colorResource(R.color.Orange),
                    containerColor = colorResource(R.color.Blueish),
                    fraction = 1f,
                    textColor = colorResource(R.color.white),
                    fontSize = Dimens.MediumTextSize
                ) {
                    if (currentQuestionIndex < quizzes.lastIndex) {
                        currentQuestionIndex += 1
                    } else if (quizzes.isNotEmpty()) {
                        onFinishQuiz(calculateScore(), quizzes.size)
                    }
                }

            }

            //Quiz Interface
        }


    }

}
