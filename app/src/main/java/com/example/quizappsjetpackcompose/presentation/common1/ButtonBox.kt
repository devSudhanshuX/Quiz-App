package com.example.quizappsjetpackcompose.presentation.common1

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.example.quizappsjetpackcompose.R
import com.example.quizappsjetpackcompose.ui.theme.Dimens
import com.example.quizappsjetpackcompose.ui.theme.Dimens.MediumTextSize


//@Preview
//@Composable
//fun PrevBB(){
//    ButtonBox(text = "Generate Quiz", padding = Dimens.SmallPading)
//}

//@Preview
//@Composable
//fun PrevBB(){
//    ButtonBox(text = "Generate Quiz", padding = Dimens.SmallPadding
//        , boarderColor = colorResource(R.color.Orange),
//        containerColor = colorResource(R.color.Blueish),
//        textColor = colorResource(R.color.white),
//        fontSize = Dimens.MediumTextSize,
//        fraction = 1f,
//    ){}
//}

@Composable
fun ButtonBox(
    modifier: Modifier = Modifier,
    text: String,
    padding: Dp = Dimens.SmallPadding,
    boarderColor: Color= colorResource(R.color.Splash),
    containerColor: Color= colorResource(R.color.Splash),
    textColor: Color= colorResource(R.color.black),
    fontSize: TextUnit= MediumTextSize,
    fraction: Float = 1f,
    onButtonClick: () -> Unit,

){
    val shape = RoundedCornerShape(Dimens.LargeCornerRadius)

    Box(
        modifier = modifier
            .padding(padding)
            .clickable{onButtonClick()}
            .fillMaxWidth(fraction)
            .height(Dimens.MediumBoxHeight)
            .clip(shape)
            .background(containerColor)
            .border(1.dp, boarderColor, shape),
        contentAlignment = Alignment.Center
    ){
        Text(
            text = text,
            fontSize = fontSize,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
            color = textColor
        )
    }
}
