package com.example.pujaerista_3tib.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.pujaerista_3tib.data.dao.KaryaDao
import com.example.pujaerista_3tib.data.dao.KoleksiDao
import com.example.pujaerista_3tib.data.dao.NoteDao
import com.example.pujaerista_3tib.data.entity.KaryaEntity
import com.example.pujaerista_3tib.data.entity.KoleksiEntity
import com.example.pujaerista_3tib.data.entity.NoteEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [NoteEntity::class, KaryaEntity::class, KoleksiEntity::class],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
    abstract fun karyaDao(): KaryaDao
    abstract fun koleksiDao(): KoleksiDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database" //membuat dan mengelola database agar pake 1 database aja
                )
                    .fallbackToDestructiveMigration()
                    .addCallback(SeedDatabaseCallback())
                    .build()
                    .also { INSTANCE = it }
            }
    }

    //memasukkan data dummy ke room database
    private class SeedDatabaseCallback : Callback() {
        override fun onOpen(db: SupportSQLiteDatabase) {
            super.onOpen(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    val sampleKarya = listOf(
                        KaryaEntity(
                            id = 1,
                            judul = "Between Two Worlds",
                            deskripsi = "Dina Salsabila",
                            kategori = "Digital Art",
                            gambarUri = "cat_digital_art"
                        ),
                        KaryaEntity(
                            id = 2,
                            judul = "Neon Geometry",
                            deskripsi = "Rafi Pratama",
                            kategori = "3D CGI",
                            gambarUri = "cat_3d_cgi"
                        ),
                        KaryaEntity(
                            id = 3,
                            judul = "The Gate",
                            deskripsi = "Nadia Putri",
                            kategori = "Ilustrasi",
                            gambarUri = "cat_ilustrasi"
                        )
                    )
                    database.karyaDao().insertAllKarya(sampleKarya)
                }
            }
        }
    }
}