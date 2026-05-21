package com.sena.androidkevin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.sena.androidkevin.ui.theme.AndroidKevinTheme
import com.sena.androidkevin.ui.theme.Screen.HomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AndroidKevinTheme {
                HomeScreen()
            }
        }
    }
}