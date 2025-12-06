// Archivo: com/example/marianavasquezcrudfirebase/MainActivity.kt
package com.example.marianavasquezcrudfirebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.marianavasquezcrudfirebase.ui.theme.MarianavasquezcrudfirebaseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MarianavasquezcrudfirebaseTheme {
                // ¡El punto de inicio es el Navegador Principal!
                NavegadorPrincipal()
            }
        }
    }
}