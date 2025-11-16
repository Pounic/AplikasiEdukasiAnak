package com.example.edukasianakindonesia.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.edukasianakindonesia.ui.story.StoryScreen // Pastikan import ini benar
import com.example.edukasianakindonesia.ui.theme.EdukasiAnakIndonesiaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EdukasiAnakIndonesiaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    // KODE INI HARUS ADA. JANGAN DIHAPUS.
                    StoryScreen(
                        modifier = Modifier.padding(innerPadding)
                    )

                }
            }
        }
    }
}