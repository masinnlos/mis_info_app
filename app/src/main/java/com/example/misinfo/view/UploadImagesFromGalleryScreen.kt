package com.example.misinfo.view

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.misinfo.R
import com.example.misinfo.types.Screen
import com.slaviboy.composeunits.dh


@Composable
fun UploadImagesFromGalleryScreen(
    navController: NavController,
    modifier: Modifier
) {
    val galleryLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) {
            navController.navigate(
                //in case the user wants to select an image from gallery to analyze
                //they will be redirected to expanded image screen
                Screen.ExpandedImageScreen.withArgs(
                    Uri.encode(
                        it.toString()
                    )
                )
            )
        }

    //otherwise they will stay in this screen
    Column(
        modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(0.1.dh))
        Box(contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "Please choose an image to analyze it")
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painterResource(id = R.drawable.drive_folder_upload_fill0_wght400_grad0_opsz48),
                        contentDescription = "Localized description",
                        modifier = Modifier.padding(vertical = 25.dp)
                    )
                }
            }
        }
        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Box(contentAlignment = Alignment.CenterEnd) {
            }
            Box(contentAlignment = Alignment.CenterEnd) {
                FloatingActionButton(onClick = { galleryLauncher.launch("image/*") }) {
                    Icon(Icons.Filled.Add, contentDescription = "Localized description")
                }
            }
        }
    }

}
