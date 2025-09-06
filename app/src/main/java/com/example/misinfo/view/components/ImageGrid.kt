package com.example.misinfo.view.components

import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.misinfo.viewModel.FileViewModel

@Composable
fun ImageGrid(
    modifier: Modifier,
    navController: NavController,
    fileViewModel: FileViewModel,
    imageList: List<Uri>
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(imageList) { uri ->
            ImageCard(
                uri,
                navController = navController,
                fileViewModel = fileViewModel
            )
        }
    }
}