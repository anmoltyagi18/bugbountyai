package com.bountyai.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bountyai.ui.theme.*

@Composable
fun SeverityBadge(severity: String, modifier: Modifier = Modifier) {
    val (color, emoji) = when (severity.lowercase()) {
        "critical" -> CriticalRed to "\uD83D\uDD34"
        "high" -> HighOrange to "\uD83D\uDFE0"
        "medium" -> MediumYellow to "\uD83D\uDFE1"
        "low" -> LowGreen to "\uD83D\uDFE2"
        "info" -> InfoBlue to "\uD83D\uDD35"
        else -> BountyGray to "\u26AA"
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(4.dp),
        color = color.copy(alpha = 0.15f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.5f))
    ) {
        Text(
            text = "$emoji ${severity.uppercase()}",
            color = color,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}
