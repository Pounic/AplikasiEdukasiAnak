package com.example.edukasianakindonesia.database.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface EdukasiDao {

    /**
     * Mengambil semua data cerita dari 'tabel_cerita'.
     * 'suspend' berarti fungsi ini akan berjalan di background (coroutine).
     */
    @Query("SELECT * FROM tabel_cerita")
    fun getSemuaCerita(): Flow<List<Cerita>>

    /**
     * Mengambil semua pertanyaan kuis.
     * @Transaction penting agar Room mengambil Pertanyaan + Pilihan
     * sebagai satu kesatuan, menghindari error data.
     */
    @Transaction
    @Query("SELECT * FROM tabel_pertanyaan")
    suspend fun getSemuaPertanyaanDanPilihan(): List<PertanyaanDanPilihan>
}