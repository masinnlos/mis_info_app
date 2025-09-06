package com.example.misinfo.view

import android.net.Uri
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
import coil.annotation.ExperimentalCoilApi
import coil.compose.rememberImagePainter
import com.example.compose.md_theme_light_onSecondary
import com.example.compose.md_theme_light_secondary
import com.example.misinfo.R
import com.example.misinfo.types.Screen
import com.example.misinfo.viewModel.FileViewModel
import java.io.File


@OptIn(ExperimentalMaterial3Api::class, ExperimentalCoilApi::class,
    ExperimentalFoundationApi::class
)
@Composable
fun ExpandedImageScreen(
    uri: Uri,
    navController: NavController,
    viewModel: FileViewModel,
    modifier: Modifier
) {
    val context = LocalContext.current
    Column(
        modifier = modifier.fillMaxSize().padding(5.dp)
    ) {
        OutlinedCard(
            border = BorderStroke(2.dp,color = md_theme_light_onSecondary),
            modifier = Modifier.fillMaxSize(),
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
                        .padding(2.dp)
                        //.offset { IntOffset(offsetX.roundToInt(), offsetY.roundToInt()) }
                        .clip(RoundedCornerShape(10.dp))
                        .width(50.dp)
                        .height(50.dp)
                        .background(md_theme_light_secondary)
                        .combinedClickable(
                            onClick = {
                                val file = File(context.cacheDir, "img.png")
                                file.createNewFile()
                                file.outputStream().use {
                                    val st = context.contentResolver.openInputStream(uri)!!
                                    st.copyTo(it)
                                    st.close()
                                    viewModel.uploadImage(file)
                                    navController.navigate(Screen.OCRResultScreen.route)
                                }
                            }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_baseline_search_24),
                        contentDescription = "Floating Window Button",
                        tint = md_theme_light_onSecondary,

                    )
                }
            }
        }
    }
}