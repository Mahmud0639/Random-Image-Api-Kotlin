package com.manuni.hello_world.api_call_random_image.api

import okhttp3.ResponseBody
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Url

interface ImageInterface {
    @GET(ImageEndpoints.IMAGE_SIZE)
    suspend fun getRandImage(@Query("random") random: Long):retrofit2.Response<ResponseBody>

    @GET
    suspend fun getImageWithUrl(@Url fullUrl: String): retrofit2.Response<ResponseBody>
}