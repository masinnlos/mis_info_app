package com.example.misinfo.data

import android.util.Log
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import retrofit2.HttpException
import java.io.File
import java.io.IOException

class FileRepository {

    suspend fun uploadImage(file: File): String {
        try {
            Log.i("uploadImage","starting!!!")
            //Here the FileApi is being initialized to send an image to extract its text
            val wordList = FileApi.instance.uploadImage(
                MultipartBody.Part.createFormData(
                    "image", file.name, file.asRequestBody()
                )
            )
            Log.i("uploadImage", wordList.joinToString(separator = " ") { it.text })
            return wordList.joinToString(separator = " ") { it.text }
        } catch (e: IOException) {
            e.printStackTrace()
            return ""
        } catch (e: HttpException) {
            e.printStackTrace()
            return ""
        }
    }
}