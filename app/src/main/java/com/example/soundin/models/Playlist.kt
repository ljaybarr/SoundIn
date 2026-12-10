package com.example.soundin.models

data class Playlist(
    val id: Int,
    val name: String,
    val songCount: String,
    val genre: Int,
    val colorHex: String,
    val isFavorite: Boolean = false
)
