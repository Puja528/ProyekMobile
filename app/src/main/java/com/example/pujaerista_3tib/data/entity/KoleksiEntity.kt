package com.example.pujaerista_3tib.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "koleksi")
data class KoleksiEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0, //kolom menyimpan ID unik koleksi
    val userId: Int, //kolom menyimpan ID pengguna yang menyimpan
    val karyaId: Int, // kolom menyimpan ID gambar/karya yang disimpan
    val kategoriKoleksi: String = "Karya", //kolom menyimpan Kategori filter ("Karya" / "Seniman")
    val savedAt: Long = System.currentTimeMillis() //kolom menyimpan Waktu gambar disimpan
)