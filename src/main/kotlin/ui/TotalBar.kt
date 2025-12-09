package ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

@Composable
fun TotalBar(total: Float) {
    Surface (
        modifier = Modifier
            .background(Color.Red)
            .fillMaxWidth()
    ) {
        Column (
            modifier = Modifier.fillMaxSize()
        ) {
            Text(text = "Total: ${total.to2Digits()}", fontSize = 24.sp)
        }
    }
}

fun Float.to2Digits(): String = String.format("%.2f", this)
