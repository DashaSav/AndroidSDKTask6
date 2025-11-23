package com.example.androidsdktask6.data

data class FlickResponse(
    val photos: Photos?,
)

data class Photos (
    val photo: List<Photo>?
)

data class Photo (
    val id: String?,
    val owner: String?,
    val secret: String?,
    val server: String?,
)
