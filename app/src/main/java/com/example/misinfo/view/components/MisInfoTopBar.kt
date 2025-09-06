package com.example.misinfo.view.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.misinfo.R
import com.example.misinfo.types.Screen

@Composable
fun MisInfoTopBar(navController: NavHostController) {
    var canPop by remember { mutableStateOf(false) }
    var expanded by remember {
        mutableStateOf(false)
    }
    DisposableEffect(navController) {
        val listener = NavController.OnDestinationChangedListener { controller, _, _ ->
            canPop = controller.previousBackStackEntry != null
        }
        navController.addOnDestinationChangedListener(listener)
        onDispose {
            navController.removeOnDestinationChangedListener(listener)
        }
    }

    val navigationIcon: (@Composable () -> Unit)? =
        if (canPop) {
            {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(imageVector = Icons.Filled.ArrowBack, contentDescription = null)
                }
            }
        } else {
            null
        }
    CenterAlignedTopAppBar(
        //maybe i need to have a viewModel in case i wanted to change the title
        // each time i jump to new page
        title = { Text(text = stringResource(id = R.string.app_name)) },
        //backgroundColor = backgroundColor,
        //contentColor = contentColor,
        navigationIcon = {
            if (navigationIcon != null) {
                navigationIcon()
            }
        },
        //colors = TopAppBarDefaults.smallTopAppBarColors(containerColor = containerColor),
        actions = {
            Box {
                IconButton(onClick = {
                    expanded = !expanded

                })
                {
                    Icon(
                        imageVector = Icons.Filled.MoreVert,
                        contentDescription = "Localized description"
                    )
                }
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(onClick = {
                        navController.navigate(Screen.SettingsScreen.route)
                    },
                        text = {
                            Text(text = "Settings")
                        })
                    DropdownMenuItem(onClick = {
                        navController.navigate(Screen.HelpScreen.route)
                    }, text = {
                        Text(text = "Help")
                    })
                    DropdownMenuItem(onClick = {
                        navController.navigate(Screen.InfoScreen.route)
                    }, text = {
                        Text(text = "Info")
                    })
                }
            }
        }

    )

}