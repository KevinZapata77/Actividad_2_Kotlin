package com.sena.androidkevin.ui.theme.Screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sena.androidkevin.ui.theme.AndroidKevinTheme
import com.sena.androidkevin.ui.theme.Sections.*

@Composable
fun HomeScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF5F5F5)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            HeaderSection()
            Spacer(modifier = Modifier.height(20.dp))

            SummarySection()
            Spacer(modifier = Modifier.height(20.dp))

            TaskSection()
            Spacer(modifier = Modifier.height(20.dp))

            BottomSection()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    AndroidKevinTheme {
        HomeScreen()
    }
}