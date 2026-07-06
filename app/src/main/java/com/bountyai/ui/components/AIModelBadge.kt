package com.bountyai.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AIModelBadge(model: String, modifier: Modifier = Modifier) {
    val (label, color) = when {
        model.contains("Groq", ignoreCase = true) ->
            "Groq Llama" to Color(0xFFFF6B35)

        model.contains("Gemini", ignoreCase = true) ->
            "Gemini Flash" to Color(0xFF4285F4)

        model.contains("Claude", ignoreCase = true) ->
            "Claude Sonnet" to Color(0xFFD4856A)

        else -> model to Color(0xFF888888)
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = color.copy(alpha = 0.12f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.4f))
    ) {
        Text(
            text = "\uD83E\uDD16 $label",
            color = color,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}
