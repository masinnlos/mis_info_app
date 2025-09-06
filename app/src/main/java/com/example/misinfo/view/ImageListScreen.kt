package com.example.misinfo.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.misinfo.view.components.ImageGrid
import com.example.misinfo.viewModel.FileViewModel
import com.example.misinfo.viewModel.ScreenshotViewModel

@Composable
fun ImageListScreen(
    modifier: Modifier,
    navController: NavController,
    viewModel: ScreenshotViewModel = viewModel(),
    fileViewModel: FileViewModel
) {
    val lst = viewModel.getScreenshotHistory()

    Column(
        modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ImageGrid(
            modifier = Modifier,
            navController = navController,
            fileViewModel = fileViewModel,
            imageList = lst
        )
    }
}

