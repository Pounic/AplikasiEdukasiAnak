package com.example.edukasianakindonesia.database.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Ini adalah 'manajer' database utama.
 * Daftar 'entities' berisi semua tabel (data class) yang kita buat.
 * 'version = 1' adalah versi skema. Jika Anda ubah tabel, ini harus naik.
 */
@Database(
    entities = [
        Cerita::class,
        Pertanyaan::class,
        Pilihan::class
    ],
    version = 1
)
abstract class EdukasiDatabase : RoomDatabase() {

    // Memberi tahu database ini untuk 'mengenal' dan 'menggunakan' DAO kita
    abstract fun edukasiDao(): EdukasiDao

    companion object {
        // @Volatile agar 'instance' ini selalu update
        // dan terlihat oleh semua thread
        @Volatile
        private var INSTANCE: EdukasiDatabase? = null

        fun getDatabase(context: Context): EdukasiDatabase {
            // 'synchronized' berarti hanya satu thread
            // yang bisa menjalankan kode ini pada satu waktu.
            // Ini mencegah pembuatan dua database secara tidak sengaja.
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    EdukasiDatabase::class.java,
                    "edukasi_database.db" // Ini nama file database Anda
                )
                    .fallbackToDestructiveMigration() // Hati-hati: ini akan hapus data lama jika versi berubah
                    .build()

                INSTANCE = instance
                instance // Mengembalikan instance yang baru dibuat
            }
        }
    }
}