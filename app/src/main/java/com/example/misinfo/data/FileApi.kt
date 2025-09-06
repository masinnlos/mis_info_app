package com.example.misinfo.data

import com.example.misinfo.data.dto.Word
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*

interface FileApi {
    //here we call an external API to send an image to extract its text
    @Headers("X-Api-Key: nMwCZ6BIy6acFbg6zLUwwg==Im9nBfpxPM8UGspM")//to get a new header you need to create a new account in https://api.api-ninjas.com/
    @Multipart//multipart because it contains an image
    @POST("v1/imagetotext")//it's a post request to this endpoint
    suspend fun uploadImage(
        @Part image: MultipartBody.Part,
    ): List<Word>


    companion object {
        private val client = OkHttpClient.Builder().build()
        //here we initialize the call
        val instance by lazy {
            Retrofit.Builder()
                //TODO: add some API url
                .baseUrl("https://api.api-ninjas.com/")
                .client(client) // add a client instance here, e.g. OkHttpClient
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(FileApi::class.java)
        }
    }
}