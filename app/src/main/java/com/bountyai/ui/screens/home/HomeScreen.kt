package com.bountyai.ui.screens.home

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.bountyai.ui.navigation.Screen
import com.bountyai.ui.theme.*

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BountyDark)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        // Header
        Text(
            text = "⚡ BountyAI",
            color = BountyGreen,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace
        )
        Text(
            text = "Bug Bounty Research Platform",
            color = BountyGray,
            fontSize = 13.sp,
            fontFamily = FontFamily.Monospace
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Stats row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard("500+", "Programs", BountyGreen, Modifier.weight(1f))
            StatCard("3", "AI Models", InfoBlue, Modifier.weight(1f))
            StatCard("4", "Platforms", HighOrange, Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Quick Actions
        Text(
            text = "Quick Actions",
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(12.dp))

        val actions = listOf(
            Triple("\uD83C\uDFAF", "Browse Programs", Screen.Programs.route),
            Triple("\uD83D\uDD0D", "Start Recon", Screen.Recon.createRoute()),
            Triple("\uD83E\uDD16", "AI Analysis", Screen.AIAnalysis.route),
            Triple("\uD83D\uDCCB", "My Reports", Screen.Reports.route),
            Triple("⚡", "Upgrade Pro", Screen.Pricing.route),
        )

        actions.forEach { (emoji, label, route) ->
            ActionButton(
                emoji = emoji,
                label = label,
                onClick = { navController.navigate(route) }
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))

        // How it works
        Text(
            text = "How BountyAI Works",
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(12.dp))

        val steps = listOf(
            "1\uFE0F\u20E3" to "Browse 500+ programs from HackerOne, Bugcrowd, Intigriti, YesWeHack",
            "2\uFE0F\u20E3" to "Confirm target is in authorized scope",
            "3\uFE0F\u20E3" to "Run automated recon (subdomains, ports, vuln scan)",
            "4\uFE0F\u20E3" to "3 AI models analyze findings simultaneously",
            "5\uFE0F\u20E3" to "Get professional HackerOne report ready to submit",
        )

        steps.forEach { (emoji, text) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                verticalAlignment = Alignment.Top
            ) {
                Text(emoji, fontSize = 20.sp)
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = text,
                    color = BountyGray,
                    fontSize = 13.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Disclaimer
        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1A0A00)
            ),
            border = BorderStroke(1.dp, HighOrange.copy(alpha = 0.3f)),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(
                text = "⚠\uFE0F Only scan targets you have explicit written permission to test. Always verify scope before scanning.",
                color = HighOrange,
                fontSize = 12.sp,
                modifier = Modifier.padding(12.dp)
            )
        }
    }
}

@Composable
fun StatCard(value: String, label: String, color: Color, modifier: Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = BountyCard),
        border = BorderStroke(1.dp, BountyBorder),
        shape = RoundedCornerShape(10.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, color = color, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(label, color = BountyGray, fontSize = 11.sp)
        }
    }
}

@Composable
fun ActionButton(emoji: String, label: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = BountyCard),
        border = BorderStroke(1.dp, BountyBorder),
        shape = RoundedCornerShape(10.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(emoji, fontSize = 22.sp)
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = label,
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f)
            )
            Text("→", color = BountyGreen, fontSize = 18.sp)
        }
    }
}
