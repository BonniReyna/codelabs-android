package com.example.myoaxaca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import com.example.myoaxaca.ui.OaxacaApp
import com.example.myoaxaca.ui.theme.MyOaxacaTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyOaxacaTheme {
                Surface {
                    val windowSize = calculateWindowSizeClass(this)
                    OaxacaApp(
                        windowSize = windowSize.widthSizeClass
                    )
                }
            }
        }
    }
}