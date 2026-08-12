package com.lionsgates.ciphermanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.lionsgates.ciphermanager.cipher.presentation.EncryptDecryptScreen
import com.lionsgates.ciphermanager.ui.theme.CipherManagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CipherManagerTheme {
                EncryptDecryptScreen()
            }
        }
    }
}