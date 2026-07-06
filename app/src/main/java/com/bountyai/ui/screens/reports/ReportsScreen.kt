package com.bountyai.ui.screens.reports

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.bountyai.data.model.Report
import com.bountyai.ui.components.SeverityBadge
import com.bountyai.ui.navigation.Screen
import com.bountyai.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportsScreen(
    navController: NavController,
    viewModel: ReportsViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val severities = listOf("all", "critical", "high", "medium", "low")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BountyDark)
    ) {
        TopAppBar(
            title = {
                Column {
                    Text(
                        "\uD83D\uDCCB My Reports",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "${state.reports.size} reports generated",
                        color = BountyGray,
                        fontSize = 12.sp
                    )
                }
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

        // Severity filters
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            severities.forEach { severity ->
                FilterChip(
                    selected = state.filterSeverity == severity,
                    onClick = { viewModel.filterBySeverity(severity) },
                    label = {
                        Text(
                            severity.replaceFirstChar { it.uppercase() },
                            fontSize = 12.sp
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = BountyGreen.copy(alpha = 0.2f),
                        selectedLabelColor = BountyGreen,
                        containerColor = BountyCard,
                        labelColor = BountyGray
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        borderColor = BountyBorder,
                        selectedBorderColor = BountyGreen.copy(alpha = 0.5f),
                        enabled = true,
                        selected = state.filterSeverity == severity
                    )
                )
            }
        }

        if (state.reports.isEmpty()) {
            // Empty state
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("\uD83D\uDCCB", fontSize = 48.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        "No reports yet",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        "Run a recon scan to generate reports",
                        color = BountyGray,
                        fontSize = 13.sp
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(
                        onClick = { navController.navigate(Screen.Recon.createRoute()) },
                        colors = ButtonDefaults.buttonColors(containerColor = BountyGreenDim),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            "\uD83D\uDD0D Start Recon",
                            color = Color.Black,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(state.reports, key = { it.id }) { report ->
                    ReportListItem(
                        report = report,
                        onClick = {
                            viewModel.selectReport(report)
                            navController.navigate(Screen.ReportDetail.createRoute(report.id))
                        },
                        onDelete = { viewModel.deleteReport(report.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ReportListItem(
    report: Report,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = BountyCard),
        border = BorderStroke(1.dp, BountyBorder),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = report.title,
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = report.program,
                        color = BountyGray,
                        fontSize = 12.sp
                    )
                }
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = "Delete",
                        tint = CriticalRed.copy(alpha = 0.6f),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SeverityBadge(severity = report.severity)

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    // Status badge
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = when (report.status) {
                            "submitted" -> BountyGreen.copy(alpha = 0.15f)
                            "draft" -> MediumYellow.copy(alpha = 0.15f)
                            else -> BountyGray.copy(alpha = 0.15f)
                        },
                        border = BorderStroke(
                            1.dp, when (report.status) {
                                "submitted" -> BountyGreen.copy(alpha = 0.5f)
                                "draft" -> MediumYellow.copy(alpha = 0.5f)
                                else -> BountyGray.copy(alpha = 0.5f)
                            }
                        )
                    ) {
                        Text(
                            text = report.status.uppercase(),
                            color = when (report.status) {
                                "submitted" -> BountyGreen
                                "draft" -> MediumYellow
                                else -> BountyGray
                            },
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = report.domain,
                    color = InfoBlue,
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = report.createdAt,
                    color = BountyGray,
                    fontSize = 10.sp
                )
            }
        }
    }
}
