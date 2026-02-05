package net.iessochoa.christiancamara.ejerciciorepasowow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import net.iessochoa.christiancamara.ejerciciorepasowow.ui.theme.EjercicioRepasoWOWTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EjercicioRepasoWOWTheme {
                WowApp()
            }
        }
    }
}