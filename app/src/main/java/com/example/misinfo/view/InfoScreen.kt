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
fun InfoScreen(navController: NavHostController, modifier: Modifier) {
    Column(
        modifier
            .fillMaxSize()
            .padding(vertical = 32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "MisInfo as a prototype application designed to \r\n implement some functionalities and should be expanded in the future",
            fontSize = 32.sp,
            modifier = Modifier.padding(5.dp),
            textAlign = TextAlign.Center,
            lineHeight = 35.sp
        )
    }
}