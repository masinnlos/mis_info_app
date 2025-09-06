package com.example.misinfo.utils

import android.graphics.Bitmap

fun createEmptyBitMap(): Bitmap {
    val w = 1
    val h = 1
    val conf = Bitmap.Config.ARGB_8888 // see other conf types
    return Bitmap.createBitmap(w, h, conf) // this creates a MUTABLE bitmap
}