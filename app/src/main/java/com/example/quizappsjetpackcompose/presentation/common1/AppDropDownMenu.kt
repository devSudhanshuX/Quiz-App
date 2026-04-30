package com.example.quizappsjetpackcompose.presentation.common1

import com.example.quizappsjetpackcompose.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.quizappsjetpackcompose.ui.theme.Dimens

@Preview
@Composable
fun PreviewAppDropDownMenu(){
    val list =listOf("Item 1", "Item 2")
    AppDropDownMenu(menuName="Drop Down", menulist =list , text = "item 1", onDropDownClick = {})
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppDropDownMenu(
    menuName: String,
    menulist: List<String>,
    text : String,
    onDropDownClick : (String) -> Unit
) {
    var isExpanded by remember {
        mutableStateOf(false)
    }

    Column (
        modifier = Modifier.fillMaxWidth()
            .padding(horizontal = Dimens.MediumPadding)
    ){
        Text(
            text = menuName,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.white)
        )
        Spacer(modifier =Modifier.height(8.dp))

        ExposedDropdownMenuBox(
            expanded = isExpanded,
            onExpandedChange = {isExpanded=!isExpanded},
        ) {
            OutlinedTextField(
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),
                value = text,
                onValueChange = {},
                readOnly = true,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = isExpanded)
                    Icon(
                        imageVector = Icons.Filled.KeyboardArrowDown, contentDescription = null,
                        modifier = Modifier
                            .weight(1f)
                            .size(Dimens.MediumIconSize),
                        tint = colorResource(R.color.black)
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedTextColor = colorResource(id = R.color.white),
                    unfocusedTextColor = colorResource(id = R.color.white),

                    focusedTrailingIconColor = colorResource(id = R.color.Blueish),
                    unfocusedTrailingIconColor = colorResource(id = R.color.Blueish),

                    focusedIndicatorColor = colorResource(id = R.color.Orange),
                    unfocusedIndicatorColor = colorResource(id = R.color.Orange),

                    focusedContainerColor = colorResource(id = R.color.Blueish),
                    unfocusedContainerColor = colorResource(id = R.color.Blueish)
                ),
                shape = RoundedCornerShape(15.dp)
            )
            DropdownMenu(
                modifier = Modifier.background(
                    colorResource(R.color.Blueish)
                ),
                expanded = isExpanded,
                onDismissRequest = {isExpanded= false},
            ) {
                menulist.forEachIndexed {index :Int, text : String->
                    DropdownMenuItem(
                        text = {Text(text= text, color = colorResource(R.color.white))},
                        onClick = {
                            onDropDownClick(menulist[index])
                            isExpanded = false
                        },
                        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                    )

                }
            }

        }

    }

}



