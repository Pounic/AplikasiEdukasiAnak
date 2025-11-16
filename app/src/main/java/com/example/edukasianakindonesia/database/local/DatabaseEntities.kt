package com.example.edukasianakindonesia.database.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Embedded
import androidx.room.Relation

// 1. ENTITY CERITA (YANG ANDA TANYAKAN)
@Entity(tableName = "tabel_cerita")
data class Cerita(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val judul: String,
    val isi_cerita: String,
    val gambar_ilustrasi: String?
)

// 2. ENTITY PERTANYAAN (JUGA DI FILE INI)
@Entity(tableName = "tabel_pertanyaan")
data class Pertanyaan(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val teks_pertanyaan: String
)

// 3. ENTITY PILIHAN (JUGA DI FILE INI)
@Entity(
    tableName = "tabel_pilihan",
    // ... (kode foreign key, dll)
)
data class Pilihan(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val id_pertanyaan: Int,
    val teks_pilihan: String,
    val apakah_benar: Boolean
)

// 4. CLASS RELASI (JUGA DI FILE INI)
data class PertanyaanDanPilihan(
    @Embedded
    val pertanyaan: Pertanyaan,
    @Relation(
        parentColumn = "id",
        entityColumn = "id_pertanyaan"
    )
    val daftarPilihan: List<Pilihan>
)