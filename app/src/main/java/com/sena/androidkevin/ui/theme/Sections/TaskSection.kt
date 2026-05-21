package com.sena.androidkevin.ui.theme.Sections

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material3.Text
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sena.androidkevin.ui.theme.Components.TaskItem

@Composable
fun TaskSection() {
    Column {
        Text(
            text = "Próximas tareas",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        TaskItem("Estudiar Jetpack Compose", "1 h")
        Spacer(modifier = Modifier.height(8.dp))

        TaskItem("Leer documentación", "30 min")
        Spacer(modifier = Modifier.height(8.dp))

        TaskItem("Practicar UI", "45 min")
    }
}

@Preview(showBackground = true)
@Composable
fun TaskSectionPreview() {
    TaskSection()
}