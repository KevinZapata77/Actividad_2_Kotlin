package com.sena.androidkevin.ui.theme.Components

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun CustomButton(texto: String, color: Color) {
    Button(
        onClick = {},
        colors = ButtonDefaults.buttonColors(
            containerColor = color
        )
    ) {
        Text(text = texto)
    }
}