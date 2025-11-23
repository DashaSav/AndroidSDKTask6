package com.example.androidsdktask6.data

import retrofit2.http.GET
import retrofit2.http.Query

const val BASE_URL = "https://www.flickr.com"

interface FlickrApi {
    @GET("/services/rest/")
    suspend fun searchPhotos(
        @Query("method") method: String = "flickr.photos.search",
        @Query("api_key") apiKey: String = "da9d38d3dee82ec8dda8bb0763bf5d9c",
        @Query("text") text: String,
        @Query("page") page: Int = 1,
        @Query("format") format: String = "json",
        @Query("nojsoncallback") callback: Int = 1,
    ): FlickResponse
}
