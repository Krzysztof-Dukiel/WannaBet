package com.wannabet.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.wannabet.app.core.designsystem.theme.WannaBetTheme
import com.wannabet.app.core.navigation.WannaBetNavHost

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WannaBetTheme {
                WannaBetNavHost()
            }
        }
    }
}