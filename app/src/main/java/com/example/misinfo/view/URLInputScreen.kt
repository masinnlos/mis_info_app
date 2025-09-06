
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.misinfo.types.Screen
import com.example.misinfo.viewModel.FileViewModel


@Composable
fun URLInputScreen(modifier: Modifier, navController: NavController, fileViewModel: FileViewModel) {
    //TODO: enter a validation check if needed, it's difficult however, to cover all cases
    //  I got always false positives/negatives.
    //  See: https://stackoverflow.com/questions/1410311/regular-expression-for-url-validation-in-javascript
    val regex = """^*""".toRegex()
    var url by remember {
        mutableStateOf("")
    }
    val context = LocalContext.current
    Column(
        modifier
            .fillMaxSize()
            .padding(vertical = 32.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Enter an URL",
            fontSize = 32.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        TextField(
            value = url,
            onValueChange = {
                url = it
            },
            placeholder = { Text("Insert Link") })
        Spacer(modifier = Modifier.height(16.dp))
        Spacer(modifier = Modifier.height(16.dp))
        FilledTonalButton(onClick = {
            if(regex.containsMatchIn(url) && url != ""){
                fileViewModel.updateText("This is a simulated Text")
                navController.navigate(Screen.OCRResultScreen.route)
                /*TODO: add a navigation to extract text as a simi function and then analyze */
            }
            else{
                Toast.makeText(context, "Please enter a valid URL", Toast.LENGTH_SHORT).show()
            }
        }) {
            Text(text = "Extract content")
        }
    }
}