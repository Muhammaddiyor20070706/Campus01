package com.example.campus

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import com.example.campus.presentation.App
import com.example.campus.presentation.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                App()
            }
        }
    }

    override fun onResume() {
        try {
            super.onResume()
        } catch (e: ClassCastException) {
            if (e.message?.contains("ClientTransaction") == false) {
                throw e
            }
        }
    }
}

@Preview
@Composable
private fun Full() {
    AppTheme {
        App()
    }
}
