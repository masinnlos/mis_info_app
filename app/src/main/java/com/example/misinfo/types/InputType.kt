package com.example.misinfo.types

import com.example.misinfo.R

enum class InputType(val ref: String, val screen: Screen, val iconId: Int) {
    URL("URL", Screen.URLInputScreen, R.drawable.link_fill0_wght400_grad0_opsz48),
    LocalFile("Local file", Screen.UploadImagesFromGalleryScreen, R.drawable.drive_folder_upload_fill0_wght400_grad0_opsz48),
    Screenshot("Screenshot", Screen.FloatingWindowScreen, R.drawable.screenshot_fill0_wght400_grad0_opsz48),
    Text("Text", Screen.TextInputScreen, R.drawable.edit_note_fill0_wght400_grad0_opsz48)
}

