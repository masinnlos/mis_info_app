package com.example.misinfo.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun SettingsScreen(navController: NavHostController, modifier: Modifier) {
    //This is a dummy Screen just for simulation, though real settings should be added
    //in the future in order to allow more customizability like the ocr api to use
    // or number of loaded image ..etc
    Column(
        modifier
            .fillMaxSize()
            .padding(vertical = 32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Add Settings here: api urls, max loaded images ..etc",
            fontSize = 26.sp,
            modifier = Modifier.padding(5.dp),
            textAlign = TextAlign.Center,
            lineHeight = 35.sp
        )
    }
}