package com.example.quizappsjetpackcompose.presentation.score

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.quizappsjetpackcompose.R
import com.example.quizappsjetpackcompose.presentation.common1.ButtonBox
import com.example.quizappsjetpackcompose.ui.theme.Dimens

@Preview
@Composable
fun PreviewScoreScreen() {
    ScoreScreen(
        score = 7,
        totalQuestions = 10,
        onPlayAgain = {}
    )
}

@Composable
fun ScoreScreen(
    score: Int,
    totalQuestions: Int,
    onPlayAgain: () -> Unit,
) {
    val percentage = if (totalQuestions > 0) {
        (score * 100) / totalQuestions
    } else {
        0
    }
    val resultMessage = when {
        percentage >= 80 -> "Excellent score"
        percentage >= 50 -> "Good attempt"
        else -> "Keep practicing"
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.Blackish))
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Quiz Complete",
                color = colorResource(R.color.Splash),
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(Dimens.LargeSpacerHeight))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(Dimens.LargeCornerRadius))
                    .background(colorResource(R.color.Blueish))
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "$score / $totalQuestions",
                    color = colorResource(R.color.white),
                    style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(Dimens.SmallSpacerHeight))

                Text(
                    text = "$percentage%",
                    color = colorResource(R.color.Orange),
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
                )

                Spacer(modifier = Modifier.height(Dimens.SmallSpacerHeight))

                Text(
                    text = resultMessage,
                    color = colorResource(R.color.Splash),
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(Dimens.ExtraLargeSpacerHeight))

            ButtonBox(
                text = "Play Again",
                padding = 0.dp,
                onButtonClick = onPlayAgain
            )
        }
    }
}
