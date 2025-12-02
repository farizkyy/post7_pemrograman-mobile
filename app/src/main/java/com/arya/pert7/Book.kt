package com.arya.pert7

import com.google.gson.annotations.SerializedName

data class Book(
    val title: String,
    @SerializedName("releaseDate")
    val release_date: String,
    val cover: String,
    val description: String
) : java.io.Serializable