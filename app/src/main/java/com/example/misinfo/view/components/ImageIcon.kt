package com.example.misinfo.view.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource

@Composable
fun ImageIcon(
    iconId: Int,
    modifier: Modifier,
    contentAlignment: Alignment,
    onClick: () -> Unit,
    tintColor: Color,
    contentDescription: String
) {
    Box(
        modifier = modifier,
        contentAlignment = contentAlignment
    ) {
        IconButton(
            onClick = onClick,
        ) {
            Icon(
                //Not sure if this style looks good, but could change it afterwards
                //modifier = Modifier.background(Color.LightGray),
                painter = painterResource(
                    id = iconId
                ),
                contentDescription = contentDescription,
                tint = tintColor
            )
        }
    }
}