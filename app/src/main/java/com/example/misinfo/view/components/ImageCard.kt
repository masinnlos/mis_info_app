package com.example.misinfo.view.components

import android.net.Uri
import android.util.Log
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedCard
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberImagePainter
import com.example.compose.md_theme_light_onSecondary
import com.example.compose.md_theme_light_secondary
import com.example.misinfo.R
import com.example.misinfo.types.Screen
import com.example.misinfo.viewModel.FileViewModel
import com.slaviboy.composeunits.dh
import com.slaviboy.composeunits.dw
import java.io.File

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun ImageCard(
    uri: Uri,
    modifier: Modifier = Modifier
        .height(0.2.dh)
        .width(0.33.dw),
    navController: NavController,
    fileViewModel: FileViewModel
) {
    val context = LocalContext.current
    Column(
        modifier = modifier
    ) {
        OutlinedCard(
            modifier = Modifier.fillMaxSize().clickable {
                Log.i("contentAlignment", uri.toString())
                Log.i("contentAlignment", Uri.encode(
                    uri.toString()
                ))
                navController.navigate(
                    Screen.ExpandedImageScreen.withArgs(
                        Uri.encode(
                            uri.toString()
                        )
                    )
                )
            },
            shape = RectangleShape,

        ) {
            Box {
                Image(
                    painter = rememberImagePainter(uri),
                    contentDescription = "screenshot",
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        //.offset { IntOffset(offsetX.roundToInt(), offsetY.roundToInt()) }
                        .clip(RoundedCornerShape(5.dp))
                        .background(md_theme_light_secondary)
                        .combinedClickable(
                            onClick = {
                                val file = File(context.cacheDir, "img.png")
                                file.createNewFile()
                                file.outputStream().use {
                                    val st = context.contentResolver.openInputStream(uri)!!
                                    st.copyTo(it)
                                    st.close()
                                    fileViewModel.uploadImage(file)
                                    navController.navigate(Screen.OCRResultScreen.route)
                                }
                            }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_baseline_search_24),
                        contentDescription = "Floating Window Button",
                        tint = md_theme_light_onSecondary

                    )
                }

            }
        }
    }
}