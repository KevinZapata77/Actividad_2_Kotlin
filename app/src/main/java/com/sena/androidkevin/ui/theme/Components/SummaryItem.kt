package com.sena.androidkevin.ui.theme.Components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun SummaryItem(numero: String, texto: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = numero,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = texto,
            fontSize = 14.sp
        )
    }
}