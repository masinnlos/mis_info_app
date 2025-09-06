package com.example.misinfo.view

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.misinfo.R
import com.example.misinfo.types.Screen
import com.example.misinfo.viewModel.FileViewModel
import com.slaviboy.composeunits.dh


@Composable
fun TextInputScreen(modifier: Modifier, navController: NavController, fileViewModel: FileViewModel) {
    val inputUIState by fileViewModel.inputUIState.collectAsState()
    val context = LocalContext.current
    var text by remember {
        mutableStateOf("")
    }
    Column(
         modifier
            .fillMaxSize()
            .padding(32.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Enter Text to analyze it",
            fontSize = 32.sp,
            textAlign = TextAlign.Center,
            lineHeight = 35.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        Spacer(modifier = Modifier.height(16.dp))
        TextField(

            value = text,
            onValueChange = {
                text = it
            },
            placeholder = { Text(stringResource(id = R.string.enter_text_placeholder)) },
        modifier = Modifier.height(height = 0.15.dh))
        Spacer(modifier = Modifier.height(16.dp))
        Spacer(modifier = Modifier.height(16.dp))
        FilledTonalButton(onClick = {
            if (text == "") {
                Toast.makeText(context, "Please enter a text", Toast.LENGTH_SHORT).show()
            } else {
                //if a user enters any text the fileviewmodel will be informed and the user will be redirected to anaylsis result
                fileViewModel.updateText(text)
                navController.navigate(Screen.MisInfoAnalyzerResultScreen.route)
            }

        }) {
            Text(text = stringResource(id = R.string.submit))
        }
    }
}

