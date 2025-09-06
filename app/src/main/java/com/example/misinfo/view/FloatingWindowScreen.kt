package com.example.misinfo.view

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.misinfo.MainActivity
import com.example.misinfo.R
import com.example.misinfo.types.Screen
import com.example.misinfo.utils.isThereAFloatingButton
import com.slaviboy.composeunits.dw

@Composable
fun FloatingWindowScreen(
    navController: NavController,
    mainActivity: MainActivity
) {
    val context = LocalContext.current
    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        FilledTonalButton(
            modifier = Modifier.size(0.5.dw),
            shape = CircleShape,
            onClick = {
                if (!isThereAFloatingButton) {
                    //just if there no floating window you can start one be launching a service
                    mainActivity.startServerFromComposable(context)
                } else {
                    Toast
                        .makeText(
                            context,
                            "There is already a Floating Button",
                            Toast.LENGTH_SHORT
                        )
                        .show()
                }

            }) {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.screenshot_keyboard_fill0_wght400_grad0_opsz48),
                    contentDescription = "",
                    modifier = Modifier.padding(vertical = 7.dp)
                )
                Text(text = "Floating Widget", modifier = Modifier.padding(vertical = 7.dp))
            }
        }
        Spacer(modifier = Modifier.padding(35.dp))
        FilledTonalButton(onClick = {
            navController.navigate(Screen.ImageListScreen.route+"/false")
        }) {
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(text = "Screenshot history", modifier = Modifier.padding(vertical = 7.dp))
                Icon(
                    painter = painterResource(id = R.drawable.ic_baseline_history_24),
                    contentDescription = "",
                    modifier = Modifier.padding(horizontal = 7.dp)
                )
            }
        }
    }
}