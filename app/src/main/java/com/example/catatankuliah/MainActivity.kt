package com.example.catatankuliah

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.Composable
import com.example.catatankuliah.ui.CatatanScreen
import com.example.catatankuliah.ui.theme.CatatanKuliahTheme

/**
 * MainActivity adalah titik masuk (entry point) utama aplikasi Android.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CatatanKuliahTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CatatanScreen()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MainActivityPreview() {
    CatatanKuliahTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            CatatanScreen()
        }
    }
}