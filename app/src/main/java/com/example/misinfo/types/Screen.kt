package com.example.misinfo.types

//This Class is used to create a unique route for each Screen
//all screens or Composables are defined in view/
sealed class Screen(val route: String) {
    object ChooseTypeScreen: Screen("choose_type_screen")
    object UploadImagesFromGalleryScreen: Screen("upload_images_from_gallery_screen")
    object TextInputScreen: Screen("text_input_screen")
    object OCRResultScreen: Screen("OCR_result_screen")
    object IndicatorsScreen: Screen("indicators_screen")
    object FloatingWindowScreen: Screen("floating_window_screen")
    object ImageListScreen: Screen("screenshot_list_screen")
    object ExpandedImageScreen: Screen("expanded_image_screen")
    object URLInputScreen: Screen("url_screen")
    object SettingsScreen: Screen("settings_screen")
    object HelpScreen: Screen("help_screen")
    object InfoScreen: Screen("info_screen")
    object MisInfoAnalyzerResultScreen: Screen("misinfo_analyzer_result_screen")

    fun withArgs(vararg args: String): String {
        return buildString {
            append(route)
            args.forEach { arg ->
                append("/$arg")
            }
        }
    }
}
