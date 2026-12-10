package com.example.pujaerista_3tib.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.pujaerista_3tib.data.entity.KaryaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface KaryaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllKarya(listKarya: List<KaryaEntity>)

    @Query("SELECT * FROM karya ORDER BY id ASC")
    fun getAllKarya(): Flow<List<KaryaEntity>>
}