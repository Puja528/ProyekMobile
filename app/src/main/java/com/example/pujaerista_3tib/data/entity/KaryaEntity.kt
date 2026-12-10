package com.example.pujaerista_3tib.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "karya")
data class KaryaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val judul: String,
    val deskripsi: String,
    val kategori: String = "Digital Art",
    val gambarUri: String
)