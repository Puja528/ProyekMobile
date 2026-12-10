package com.example.pujaerista_3tib.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes") //struktur tabel
data class NoteEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0, //kolom menyimpan ID
    val title: String, //kolom menyimpan judul
    val content: String, //kolom menyimpan konten
    val imagePath: String? = null, //kolom menyimpan lokasi/path gambar
    val createdAt: Long = System.currentTimeMillis() //kolom menyimpan waktu pembuatan draft
)