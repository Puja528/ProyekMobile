package com.example.pujaerista_3tib.data.remote

import com.google.gson.annotations.SerializedName

data class NoteDto(
    val id: Int? = null,
    val title: String,
    val content: String,
    @SerializedName("image_url") val imageUrl: String? = null
)

data class KoleksiDto(
    val id: Int? = null,
    @SerializedName("user_id") val userId: Int,
    @SerializedName("karya_id") val karyaId: Int
)