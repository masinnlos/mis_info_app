package com.example.misinfo.view

import android.util.Log
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.compose.md_theme_dark_primary
import com.example.misinfo.R
import com.example.misinfo.viewModel.FileViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun IndicatorsScreen(navController: NavController, viewModel: FileViewModel) {
    val inputUIState by viewModel.inputUIState.collectAsState()
    val lst = listOf(
        IndicatedText("The Rochdale Herald", Color.Magenta, "not a trustable Source"),
        IndicatedText(" 9 November at 07:51 - € Trudeau Promises Canadian Citizens A Wall. 'U.S. Will Pay' #Election2016, #Wall"),
        IndicatedText(
            " Trudeau Promises Canadian Citizens A Wall.",
            Color.Yellow,
            "Fake news"
        ),
        IndicatedText(" 'U.S. Will Pay' - The Rochdale Herald "),
        IndicatedText(
            "Canadian Premier Justin Trudeau reacted to the news of Donald Trump's election as US President by announcing plans for a wall to be built along the US/Cana",
            Color.Green,
            "Too weird information"
        ),
        IndicatedText(" THE ROCHDALE HERALD STIAN WIESEL Like Comment # Share B- OG o Rodger Cook, Paul Pleiger and 133 others Chronological ~ 71 shares\""),

        )
    if (inputUIState == "") {
        CircularProgressIndicator()
    }
    Log.e("VALUE", (inputUIState != "").toString())
    LazyColumn(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Text(
                text = stringResource(id = R.string.detected_indicators_result),
                fontSize = 23.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier
                    .padding(3.dp)
                    .fillMaxWidth(),
                shape = RectangleShape
            ) {
                TextWithIndicators(iTexts = lst)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = stringResource(id = R.string.list_indicators),
                fontSize = 23.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
        items(items = lst, itemContent = {
            if (md_theme_dark_primary != it.color) {
                Card(
                    modifier = Modifier
                        .padding(7.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(5.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(5.dp)
                    ) {
                        Text(
                            buildAnnotatedString {
                                append(stringResource(id = R.string.indicator_text) + " ")
                                withStyle(style = SpanStyle(color = it.color)) {
                                    append(it.text)
                                }
                            },
                            modifier = Modifier.padding(3.dp)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = stringResource(id = R.string.indicator_explanation) + " " + it.explanation,
                            modifier = Modifier.padding(3.dp)
                        )
                    }
                }
            }
        })
    }
}


@Composable
fun TextWithIndicators(iTexts: List<IndicatedText>) {
    Text(
        buildAnnotatedString {
            iTexts.forEach {

                withStyle(style = SpanStyle(color = it.color)) {
                    append(it.text)
                }
            }
        },
        modifier = Modifier.padding(5.dp)
    )
}

data class IndicatedText(
    val text: String,
    val color: Color = md_theme_dark_primary,
    val explanation: String = ""
);
