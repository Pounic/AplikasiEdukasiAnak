package com.example.edukasianakindonesia

import android.app.Application
import androidx.room.Room // <-- Pastikan ini di-import
// Import yang benar sesuai nama paket Anda
import com.example.edukasianakindonesia.database.local.EdukasiDatabase

class EdukasiApplication : Application() {

    /**
     * 'lazy' berarti database hanya akan dibuat
     * saat pertama kali dibutuhkan.
     * * Kita tambahkan tipe data : EdukasiDatabase agar Kotlin tahu
     * variabel 'database' ini adalah instance dari EdukasiDatabase.
     */
    val database: EdukasiDatabase by lazy {
        Room.databaseBuilder(
            this,
            EdukasiDatabase::class.java,
            "edukasi_database" // Ini adalah nama file database Anda
        ).build()
    }
}