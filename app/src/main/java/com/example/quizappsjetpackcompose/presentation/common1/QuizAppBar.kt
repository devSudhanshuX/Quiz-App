package com.example.quizappsjetpackcompose.presentation.common1

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import com.example.quizappsjetpackcompose.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizAppBar(
    quizCategory: String,
    onBackClick: ()-> Unit,
){
    TopAppBar(
        modifier = Modifier.fillMaxWidth(),
        colors = TopAppBarDefaults.mediumTopAppBarColors(
            containerColor = colorResource(R.color.Blueish),
            actionIconContentColor = colorResource(R.color.Splash),
            navigationIconContentColor = colorResource(R.color.Splash),
        ),
        title = {
            Text(
                text = quizCategory,
                color = colorResource(R.color.Splash),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(painterResource(R.drawable.backicon), contentDescription = "")
            }
        },

    )
}

//@Preview(showSystemUi = true)
//@Composable
//fun preqzap(){
//    QuizAppBar()
//}