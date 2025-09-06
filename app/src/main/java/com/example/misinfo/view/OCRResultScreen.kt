package com.example.misinfo.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.misinfo.R
import com.example.misinfo.types.Screen
import com.example.misinfo.viewModel.FileViewModel

@Composable
fun OCRResultScreen(navController: NavController, viewModel: FileViewModel) {
    val inputUIState by viewModel.inputUIState.collectAsState()
    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (inputUIState == "") {
            CircularProgressIndicator()
        } else {
            Text(
                text = stringResource(id = R.string.extracted_text),
                fontSize = 23.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            TextField(
                value = inputUIState,
                onValueChange = { viewModel.updateText(it) },
            )
            Spacer(modifier = Modifier.height(32.dp))
            FilledTonalButton(onClick = { navController.navigate(Screen.MisInfoAnalyzerResultScreen.route) }) {
                Text(text = "Analyze")
            }
        }
    }
}