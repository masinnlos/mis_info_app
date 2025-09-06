package com.example.misinfo

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import com.example.misinfo.types.Screen
import com.example.misinfo.utils.DeepLinksURI
import com.example.misinfo.view.*
import com.example.misinfo.viewModel.FileViewModel
/*
* This function is responsible for navigation between Composables
* Inside of it there is a a list of Composables, in each one you find
* the route into it, which should be unique, and each route
* leads to a Composable. So in case you want to add any new screen
* just create a composable function like the ones inside view and
* create a responsible Screen instance in types/Screen.kt and
* add both to a new composable inside the navHost
* */
@Composable
fun Navigation(
    navController: NavHostController,
    activity: MainActivity,
    modifier: Modifier
) {
    //initialize viewModels here to have interaction between Composable functions
    val fileViewModel = FileViewModel()
    NavHost(
        navController = navController,
        startDestination = Screen.ChooseTypeScreen.route,
    ) {
        composable(Screen.ChooseTypeScreen.route) {
            ChooseTypeScreen(navController = navController, modifier)
        }
        composable(Screen.FloatingWindowScreen.route) {
            FloatingWindowScreen(navController = navController, activity)
        }
        composable(Screen.TextInputScreen.route) {
            TextInputScreen(modifier = modifier, navController = navController, fileViewModel)
        }
        composable(Screen.UploadImagesFromGalleryScreen.route) {
            UploadImagesFromGalleryScreen(
                navController = navController,
                modifier
            )
        }
        composable(Screen.OCRResultScreen.route) {
            OCRResultScreen(navController = navController, viewModel = fileViewModel)
        }

        composable(Screen.IndicatorsScreen.route) {
            IndicatorsScreen(navController = navController, viewModel = fileViewModel)
        }
        composable(Screen.URLInputScreen.route) {
            URLInputScreen(
                modifier = modifier,
                navController = navController,
                fileViewModel = fileViewModel
            )
        }
        composable(Screen.SettingsScreen.route) {
            SettingsScreen(modifier = modifier, navController = navController)
        }
        composable(Screen.InfoScreen.route) {
            InfoScreen(modifier = modifier, navController = navController)
        }
        composable(Screen.HelpScreen.route) {
            HelpScreen(modifier = modifier, navController = navController)
        }

        composable(
            Screen.MisInfoAnalyzerResultScreen.route
        ) {
            MisInfoAnalyzerResultScreen(
                modifier = modifier,
                navController = navController,
                fileViewModel = fileViewModel
            )
        }
        composable(Screen.ImageListScreen.route + "/{local}",
            arguments = listOf(
                navArgument("local") {
                    type = NavType.BoolType
                }
            )
        ) {
            ImageListScreen(
                modifier = modifier, navController = navController,
                fileViewModel = fileViewModel
            )
        }
        composable(
            route = Screen.ExpandedImageScreen.route + "/{uri}",
            arguments = listOf(
                navArgument("uri") {
                    type = NavType.StringType
                }
            ),
            deepLinks = listOf(navDeepLink { uriPattern = "$DeepLinksURI{uri}" })
        ) {
            ExpandedImageScreen(
                uri = Uri.parse(it.arguments!!.getString("uri")),
                navController = navController,
                viewModel = fileViewModel,
                modifier = modifier
            )
        }
    }
}