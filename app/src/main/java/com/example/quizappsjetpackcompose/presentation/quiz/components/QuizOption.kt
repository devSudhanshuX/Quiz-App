package com.example.quizappsjetpackcompose.presentation.quiz.components

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.AnimationConstants.DefaultDurationMillis
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quizappsjetpackcompose.ui.theme.Dimens
import com.example.quizappsjetpackcompose.ui.theme.Dimens.MediumBoxHeight
import com.example.quizappsjetpackcompose.ui.theme.Dimens.SmallCircleShape
import com.example.quizappsjetpackcompose.R


@Preview
@Composable
fun PreviewQuizOption(){
    QuizOption(
        optionNumber = "A",
        options = "hardwork is the key to success",
        selected = false,
        onOptionClick = {},
        onUnselectedOption = {},
    )
}


@Composable
fun QuizOption(
    optionNumber: String,
    options: String,
    selected : Boolean,
    onOptionClick :()-> Unit,
    onUnselectedOption:() -> Unit
){
    val optionTextColor = if(selected) colorResource(id = R.color.white) else colorResource(id = R.color.black)
    val transition = updateTransition(selected, label = "selected")

    val startColor by transition.animateColor  (
        transitionSpec = { tween(durationMillis = DefaultDurationMillis, easing = LinearEasing) },
        label = "startColor"
    ){
        selectedBox->
        if (selectedBox) colorResource(R.color.Orange)
        else colorResource(R.color.white)
    }
    Box(
        modifier = Modifier
            .noRippleClickable{ onOptionClick()}
            .fillMaxWidth()
            .height(MediumBoxHeight)
            .clip(RoundedCornerShape(Dimens.LargeCornerRadius))
            .background(
                color = startColor,
                shape = RoundedCornerShape(16.dp)
            )
    ) {
        Row (
            modifier = Modifier.padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (selected) {
                Box(
                    modifier = Modifier
                        .size(SmallCircleShape)
                        .weight(1.5f)
                        .shadow(10.dp, CircleShape, true, colorResource(R.color.black),)
                        .clip(CircleShape)
                        .background(colorResource(R.color.Orange)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = optionNumber,
                        fontWeight = FontWeight.Bold,
                        fontSize = 26.sp,
                        color = colorResource(R.color.white),
                        textAlign = TextAlign.Center

                    )
                }
            } else {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(CircleShape)
                        .size(SmallCircleShape)
                )
            }
            Spacer(
                modifier = Modifier
                    .width(8.dp)
                    .weight(0.6f)
            )
            Text(
                modifier = Modifier.weight(7.1f),
                text = options,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                maxLines = 3,
                color = optionTextColor
            )
            if (!selected){

                Box(
                    modifier = Modifier
                        .weight(1.5f)
                        .shadow(10.dp, CircleShape, true, colorResource(R.color.black),)
                        .clip(CircleShape)
                        .size(SmallCircleShape)
                        .background(colorResource(R.color.Splash)),
                    contentAlignment = Alignment.Center
                ){
                    IconButton(onClick={onUnselectedOption()}) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "close",
                            tint = colorResource(R.color.white)
                        )
                    }
                }
            }
            else{
                Box(
                    modifier = Modifier
                        .weight(1.5f)
                        .clip(CircleShape)
                        .size(SmallCircleShape)
                )
            }
        }
    }

}


fun Modifier.noRippleClickable(onClick: () -> Unit): Modifier = composed{
    this.clickable(
        indication = null,
        interactionSource = remember { MutableInteractionSource()}){
        onClick()
    }

}





