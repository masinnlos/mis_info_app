package com.example.misinfo.viewModel

import android.net.Uri
import android.os.Environment
import androidx.lifecycle.ViewModel
import java.io.File
import java.io.FileFilter
import java.util.regex.Pattern


class ScreenshotViewModel : ViewModel() {

    // Expose screen UI state
    private val screenshotNamePattern = Pattern.compile("screenshot[0-9]*.jpg")

    //this function gets all images that match the pattern, which i use to save screenshots
    fun getScreenshotHistory(): List<Uri> {
        val lst = File(
            Environment.getExternalStorageDirectory()
                .toString() + "/Download/"
        ).listFiles(FileFilter {
            screenshotNamePattern.matcher(it.name).matches()
        })!!.filter {
            it.exists()
        }.map { Uri.fromFile(it) }.asReversed()
        return lst

    }

}