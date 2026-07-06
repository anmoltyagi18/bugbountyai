package com.bountyai.ui.screens.recon

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.bountyai.ui.components.*
import com.bountyai.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReconResultScreen(
    navController: NavController,
    viewModel: ReconViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val result = state.result

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BountyDark)
    ) {
        TopAppBar(
            title = {
                Text(
                    "Recon Results",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = BountyGreen
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = BountyCard)
        )

        if (result == null) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("\uD83D\uDD0D", fontSize = 48.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        "No scan results yet",
                        color = BountyGray,
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Start a recon scan first",
                        color = BountyGray,
                        fontSize = 13.sp
                    )
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp)
            ) {
                // Domain header
                Card(
                    colors = CardDefaults.cardColors(containerColor = BountyCard),
                    border = BorderStroke(1.dp, BountyGreen.copy(alpha = 0.3f)),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            "✅ Scan Complete",
                            color = BountyGreen,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            result.domain,
                            color = BountyGray,
                            fontSize = 13.sp,
                            fontFamily = FontFamily.Monospace
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "Total findings: ${result.totalFindings}",
                            color = InfoBlue,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Stats row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ReconStatusCard(
                        title = "Subdomains",
                        count = result.subdomains.size,
                        icon = "\uD83C\uDF10",
                        color = InfoBlue,
                        modifier = Modifier.weight(1f)
                    )
                    ReconStatusCard(
                        title = "Alive",
                        count = result.aliveHosts.size,
                        icon = "\uD83D\uDFE2",
                        color = LowGreen,
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ReconStatusCard(
                        title = "Vulns",
                        count = result.vulnerabilities.size,
                        icon = "⚠\uFE0F",
                        color = CriticalRed,
                        modifier = Modifier.weight(1f)
                    )
                    ReconStatusCard(
                        title = "Ports",
                        count = result.openPorts.size,
                        icon = "\uD83D\uDD13",
                        color = HighOrange,
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Alive hosts
                if (result.aliveHosts.isNotEmpty()) {
                    Text(
                        "\uD83D\uDFE2 Alive Hosts (${result.aliveHosts.size})",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    result.aliveHosts.take(15).forEach { host ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = BountyCard),
                            border = BorderStroke(1.dp, BountyBorder),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 3.dp)
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    host.url,
                                    color = InfoBlue,
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily.Monospace
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text(
                                        "[${host.statusCode}]",
                                        color = if (host.statusCode in 200..299) LowGreen else HighOrange,
                                        fontSize = 11.sp,
                                        fontFamily = FontFamily.Monospace
                                    )
                                    if (host.title.isNotEmpty()) {
                                        Text(
                                            host.title,
                                            color = BountyGray,
                                            fontSize = 11.sp,
                                            maxLines = 1
                                        )
                                    }
                                }
                                if (host.tech.isNotEmpty()) {
                                    Text(
                                        host.tech.joinToString(", "),
                                        color = IntigritiPurple,
                                        fontSize = 10.sp
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Vulnerabilities
                if (result.vulnerabilities.isNotEmpty()) {
                    Text(
                        "⚠\uFE0F Vulnerabilities (${result.vulnerabilities.size})",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    result.vulnerabilities.forEach { vuln ->
                        VulnCard(vuln = vuln)
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Open ports
                if (result.openPorts.isNotEmpty()) {
                    Text(
                        "\uD83D\uDD13 Open Ports (${result.openPorts.size})",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    result.openPorts.forEach { port ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = BountyCard),
                            border = BorderStroke(1.dp, BountyBorder),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    "Port ${port.port}",
                                    color = HighOrange,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.Monospace
                                )
                                Text(
                                    port.service,
                                    color = Color.White,
                                    fontSize = 12.sp
                                )
                                Text(
                                    port.state,
                                    color = if (port.state == "open") LowGreen else BountyGray,
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
