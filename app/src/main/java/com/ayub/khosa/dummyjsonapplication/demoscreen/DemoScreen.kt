package com.ayub.khosa.dummyjsonapplication.demoscreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun DemoScreen(viewModel: DemoScreenViewModel = hiltViewModel()) {

    var url = ""
    url = "https://dummyjson.com/products/category/motorcycle"
    url = "https://dummyjson.com/products/category-list"
    url = "https://dummyjson.com/products/category/smartphones"

    Column(modifier = Modifier.padding(top = 80.dp, start = 10.dp, end = 10.dp)) {
        Button(
            onClick = {
                viewModel.postUserData(url)
            },
            shape = RectangleShape,

            ) {
            Text(text = "Click Me Button", style = MaterialTheme.typography.titleMedium)
        }

    }


}