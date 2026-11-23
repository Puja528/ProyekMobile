package com.example.pujaerista_3tib.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.pujaerista_3tib.data.entity.NoteEntity

@Dao
interface NoteDao { //petugas database
    @Query("SELECT * FROM notes ORDER BY createdAt DESC")
    suspend fun getAll(): List<NoteEntity> //mengambil data
    @Insert
    suspend fun insert(note: NoteEntity) //memasukkan data
    @Delete
    suspend fun delete(note: NoteEntity) //menghapus data
}