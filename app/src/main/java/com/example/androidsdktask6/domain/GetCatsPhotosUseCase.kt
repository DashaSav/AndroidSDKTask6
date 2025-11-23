package com.example.androidsdktask6.domain

import com.example.androidsdktask6.data.FlickrRepository
import com.example.androidsdktask6.ui.ImageItem

class GetCatsPhotosUseCase {
    private val repository: FlickrRepository = FlickrRepository()

    suspend operator fun invoke(page: Int) = repository.searchCats(page).map { it.toUi() }
}

fun FlickrPhoto.toUi() = ImageItem(
    previewUrl = "https://live.staticflickr.com/$server/${id}_${secret}_t.jpg",
    url = "https://live.staticflickr.com/$server/${id}_${secret}_b.jpg",
)