package com.example.pujaerista_3tib.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.pujaerista_3tib.data.entity.KaryaEntity
import com.example.pujaerista_3tib.data.entity.KoleksiEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface KoleksiDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertKoleksi(koleksi: KoleksiEntity)

    @Query("DELETE FROM koleksi WHERE userId = :userId AND karyaId = :karyaId")
    suspend fun deleteByKarya(userId: Int, karyaId: Int)

    @Query("SELECT EXISTS(SELECT 1 FROM koleksi WHERE userId = :userId AND karyaId = :karyaId)")
    fun isKaryaSaved(userId: Int, karyaId: Int): Flow<Boolean>

    @Query("""
        SELECT karya.* FROM karya 
        INNER JOIN koleksi ON karya.id = koleksi.karyaId 
        WHERE koleksi.userId = :userId 
        ORDER BY koleksi.savedAt DESC
    """)
    fun getKaryaTersimpan(userId: Int): Flow<List<KaryaEntity>>
}