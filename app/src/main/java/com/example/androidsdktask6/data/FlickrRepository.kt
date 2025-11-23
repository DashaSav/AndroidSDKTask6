package com.example.androidsdktask6.data

import com.example.androidsdktask6.domain.FlickrPhoto
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class FlickrRepository {
    private val api: FlickrApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FlickrApi::class.java)
    }

    suspend fun searchCats(page: Int): List<FlickrPhoto> {
        val response = api.searchPhotos(text = "cats", page = page)
        return response.photos?.photo?.map{
            FlickrPhoto(
                id = it.id.orEmpty(),
                owner = it.owner.orEmpty(),
                secret = it.secret.orEmpty(),
                server = it.server.orEmpty(),
            )
        } ?: emptyList()
    }
}