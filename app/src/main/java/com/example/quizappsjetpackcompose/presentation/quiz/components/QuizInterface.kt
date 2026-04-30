package com.example.quizappsjetpackcompose.presentation.quiz.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.text.HtmlCompat
import com.example.quizappsjetpackcompose.data.rremote.dto1.Quiz
import com.example.quizappsjetpackcompose.ui.theme.Dimens

@Preview
@Composable
fun PreviewQuizInterface(){
    QuizInterface(
        quiz = Quiz(
            category = "Entertainment: Cartoon & Animations",
            correct_answer = "Doraemon",
            difficulty = "easy",
            incorrect_answers = listOf("Ben 10", "Oggy", "Omniverse"),
            question = "Which cartoon has a robotic cat?",
            type = "multiple"
        ),
        onOptionSelected = {},
        qNumber = 1,
        selectedOptionIndex = -1
    )
}

@Composable
fun QuizInterface(
    quiz: Quiz,
    onOptionSelected: (Int) -> Unit,
    qNumber: Int,
    selectedOptionIndex: Int,
    modifier: Modifier = Modifier,
    options: List<String> = emptyList(),
){
    val quizOptions = remember(quiz, options) {
        options.ifEmpty { (quiz.incorrect_answers + quiz.correct_answer).shuffled() }
    }
    val labels = listOf("A", "B", "C", "D")

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ){
        Column(
            modifier = Modifier.wrapContentWidth()
        ){
            Row (
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                   modifier = Modifier.weight(1f),
                    text = "$qNumber",
                    color = colorResource(id = com.example.quizappsjetpackcompose.R.color.white),
                    fontSize = Dimens.SmallTextSize
                )
                Text(
                    modifier = Modifier.weight(9f),
                    text = quiz.question.decodeHtml(),
                    color = colorResource(id = com.example.quizappsjetpackcompose.R.color.white),
                    fontSize = Dimens.SmallTextSize
                )
            }
            Spacer(modifier = Modifier.height(Dimens.LargeSpacerHeight))

            Column(
                modifier = Modifier.padding(horizontal = 15.dp)
            ) {
                Column {
                    quizOptions.forEachIndexed { index, optionText ->
                        if (optionText.isNotEmpty()){
                            QuizOption(
                                optionNumber = labels.getOrElse(index) { (index + 1).toString() },
                                options = optionText.decodeHtml(),
                                selected = selectedOptionIndex == index,
                                onOptionClick = {onOptionSelected(index)},
                                onUnselectedOption = {onOptionSelected(-1)}
                            )

                        }
                        Spacer(modifier = Modifier.height(Dimens.SmallSpacerHeight))
                    }
                }
                Spacer(modifier = Modifier.height(Dimens.ExtraLargeSpacerHeight))
            }
        }
    }

}

private fun String.decodeHtml(): String {
    return HtmlCompat.fromHtml(this, HtmlCompat.FROM_HTML_MODE_LEGACY).toString()
}
