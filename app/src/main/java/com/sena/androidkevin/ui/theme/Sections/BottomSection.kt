package com.sena.androidkevin.ui.theme.Sections

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.sena.androidkevin.ui.theme.Components.CustomButton

@Composable
fun BottomSection() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        CustomButton("Eliminar", Color.LightGray)
        CustomButton("Nueva tarea", Color(0xFF6C3EF4))
    }
}