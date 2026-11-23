package com.example.pujaerista_3tib.Note

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.pujaerista_3tib.data.dao.NoteDao
import com.example.pujaerista_3tib.data.entity.NoteEntity

@Database( //database utama yang menghubungkan NoteEntity dengan NoteDao
    entities = [NoteEntity::class], //mendaftarkan tabel yang ada
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao //jembatan akses dengan NoteDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database" //membuat file database lokal
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
    }
}