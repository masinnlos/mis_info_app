package com.example.misinfo.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.misinfo.R
import com.example.misinfo.types.InputType


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChooseTypeScreen(navController: NavController, modifier: Modifier) {
    val listItems = InputType.values()
    val data = listOf("Item 1", "Item 2", "Item 3", "Item 4", "Item 5")
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(5.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(8.dp)
        ) {
            items(listItems.size) { index ->
                InputCard(navController, modifier, inputType = listItems[index])
            }
        }
    }

}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InputCard(navController: NavController, modifier: Modifier, inputType: InputType) {
    Card(
        Modifier
            .fillMaxSize()
            .padding(vertical = 15.dp, horizontal = 15.dp)
            .clickable(onClick = { navController.navigate(inputType.screen.route) }),

        ) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(5.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.padding(vertical = 15.dp, horizontal = 5.dp)
            ) {
                Icon(
                    painter = painterResource(inputType.iconId),
                    contentDescription = stringResource(id = R.string.delete_image)
                )
            }
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.padding(vertical = 15.dp, horizontal = 5.dp)
            ) {
                Text(
                    text = inputType.ref,
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

