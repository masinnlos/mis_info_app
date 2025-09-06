package com.example.misinfo.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Text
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
fun MisInfoAnalyzerResultScreen(
    modifier: Modifier,
    navController: NavController,
    fileViewModel: FileViewModel
) {
    val inputUIState by fileViewModel.inputUIState.collectAsState()
    val inputAnalysisResState by fileViewModel.inputAnalysisResState.collectAsState()

    Column(
        modifier
            .fillMaxSize()
            .padding(vertical = 32.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Analysis Result: ",
            fontSize = 30.sp,
            modifier = Modifier.padding(5.dp),
            textAlign = TextAlign.Center
        )
        Text(
            "${inputAnalysisResState.toString().subSequence(0, 5)} %",
            fontSize = 45.sp,
            modifier = Modifier.padding(5.dp),
            textAlign = TextAlign.Center
        )
        FilledTonalButton(onClick = { navController.navigate(Screen.IndicatorsScreen.route) }) {
            Text(text = stringResource(id = R.string.find_indicators))
        }
    }


}