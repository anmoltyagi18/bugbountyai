package com.bountyai.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bountyai.data.model.Vulnerability
import com.bountyai.data.model.severityColor
import com.bountyai.ui.theme.*

@Composable
fun VulnCard(
    vuln: Vulnerability,
    modifier: Modifier = Modifier
) {
    val color = Color(vuln.severityColor)
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = BountyCard
        ),
        border = BorderStroke(1.dp, color.copy(alpha = 0.4f)),
        shape = RoundedCornerShape(10.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = vuln.name.ifEmpty { "Unknown Finding" },
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f)
                )
                SeverityBadge(severity = vuln.severity)
            }

            if (vuln.description.isNotEmpty()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = vuln.description,
                    color = BountyGray,
                    fontSize = 12.sp,
                    maxLines = 2
                )
            }

            if (vuln.matchedAt.isNotEmpty()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = vuln.matchedAt,
                    color = InfoBlue,
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace
                )
            }

            if (vuln.cveId.isNotEmpty()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = vuln.cveId.joinToString(", "),
                    color = HighOrange,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
