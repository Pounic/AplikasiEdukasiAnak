package com.example.edukasianakindonesia.ui.story

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.edukasianakindonesia.EdukasiApplication
import com.example.edukasianakindonesia.database.local.Cerita
import com.example.edukasianakindonesia.database.local.EdukasiDao
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map // <-- TAMBAHKAN IMPORT 'map'
import kotlinx.coroutines.flow.stateIn

data class StoryUiState(
    val daftarCerita: List<Cerita> = listOf()
)

class StoryViewModel(private val edukasiDao: EdukasiDao) : ViewModel() {

    /**
     * Ini adalah cara REAKTIF.
     * 1. 'edukasiDao.getSemuaCerita()' mengambil 'Flow<List<Cerita>>'.
     * 2. '.map' mengubah 'Flow<List<Cerita>>' menjadi 'Flow<StoryUiState>'.
     * 3. '.stateIn' mengubah 'Flow' panas itu menjadi 'StateFlow' yang bisa
     * diamati oleh UI dan akan otomatis update.
     */
    val uiState: StateFlow<StoryUiState> =
        edukasiDao.getSemuaCerita() // <-- Mengambil Flow dari DAO
            .map { daftar -> StoryUiState(daftarCerita = daftar) } // <-- Mengubahnya ke UiState
            .stateIn( // <-- Menjadikannya StateFlow
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000L),
                initialValue = StoryUiState() // <-- Nilai awal (daftar kosong)
            )

    // BLOK 'init' DAN FUNGSI 'ambilSemuaCerita()' BISA ANDA HAPUS
    // KARENA SUDAH DIGANTIKAN OLEH KODE '.stateIn' DI ATAS.

    /**
     * Factory Anda sudah SEMPURNA. Jangan diubah.
     */
    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as EdukasiApplication)
                val dao = application.database.edukasiDao()
                StoryViewModel(dao)
            }
        }
    }
}