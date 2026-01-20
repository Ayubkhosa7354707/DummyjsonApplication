package com.ayub.khosa.dummyjsonapplication.productscreen

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.ayub.khosa.dummyjsonapplication.utils.PrintLogs

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ImagePager(imageUrls: List<String>) {
    // 1. Initialize PagerState
    val pagerState = rememberPagerState(pageCount = { imageUrls.size })

    PrintLogs.printInfo(" pagerState -- "+pagerState.pageCount)
    HorizontalPager(
        state = pagerState,
        modifier = Modifier.wrapContentSize()
    ) { page ->
        // 2. Display Image for each page
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .padding(16.dp)
        ) {
            AsyncImage(
                model = imageUrls[page],
                contentDescription = "Image $page",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
    }
}
