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
fun ReconScreen(
    navController: NavController,
    initialDomain: String = "",
    initialProgram: String = "",
    viewModel: ReconViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(initialDomain, initialProgram) {
        if (initialDomain.isNotEmpty()) viewModel.updateDomain(initialDomain)
        if (initialProgram.isNotEmpty()) viewModel.updateProgramName(initialProgram)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BountyDark)
    ) {
        TopAppBar(
            title = {
                Text(
                    "\uD83D\uDD0D Recon Scanner",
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

        if (state.isScanning) {
            // Scanning view
            ScanningView(state = state)
        } else if (state.result != null) {
            // Results view
            ReconResultView(
                state = state,
                navController = navController
            )
        } else {
            // Input form
            ReconInputForm(
                state = state,
                viewModel = viewModel
            )
        }
    }
}

@Composable
private fun ReconInputForm(
    state: ReconUiState,
    viewModel: ReconViewModel
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        // Tools status
        state.toolsStatus?.let { tools ->
            Card(
                colors = CardDefaults.cardColors(containerColor = BountyCard),
                border = BorderStroke(1.dp, BountyBorder),
                shape = RoundedCornerShape(10.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        "Backend Tools Status",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        ToolStatus("Subfinder", tools.subfinder)
                        ToolStatus("HTTPX", tools.httpx)
                        ToolStatus("Nuclei", tools.nuclei)
                        ToolStatus("Nmap", tools.nmap)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Domain input
        Text(
            "Target Domain",
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(6.dp))
        OutlinedTextField(
            value = state.domain,
            onValueChange = viewModel::updateDomain,
            placeholder = { Text("example.com", color = BountyGray) },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = BountyGreen,
                unfocusedBorderColor = BountyBorder,
                cursorColor = BountyGreen,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
            ),
            shape = RoundedCornerShape(10.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Program name
        Text(
            "Program Name",
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(6.dp))
        OutlinedTextField(
            value = state.programName,
            onValueChange = viewModel::updateProgramName,
            placeholder = { Text("e.g., Google VRP", color = BountyGray) },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = BountyGreen,
                unfocusedBorderColor = BountyBorder,
                cursorColor = BountyGreen,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
            ),
            shape = RoundedCornerShape(10.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Scope confirmation
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.clickable { viewModel.toggleScopeConfirmed() }
        ) {
            Checkbox(
                checked = state.scopeConfirmed,
                onCheckedChange = { viewModel.toggleScopeConfirmed() },
                colors = CheckboxDefaults.colors(
                    checkedColor = BountyGreen,
                    uncheckedColor = BountyGray
                )
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                "I confirm this domain is within the program's authorized scope and I have permission to test it.",
                color = if (state.scopeConfirmed) BountyGreen else BountyGray,
                fontSize = 12.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Scan phases preview
        Card(
            colors = CardDefaults.cardColors(containerColor = BountyCard),
            border = BorderStroke(1.dp, BountyBorder),
            shape = RoundedCornerShape(10.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    "Scan Phases",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(8.dp))
                state.scanPhases.forEach { phase ->
                    ReconPhaseIndicator(
                        phase = phase,
                        isActive = false,
                        isComplete = false,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Error
        state.error?.let { error ->
            Card(
                colors = CardDefaults.cardColors(containerColor = CriticalRed.copy(alpha = 0.1f)),
                border = BorderStroke(1.dp, CriticalRed.copy(alpha = 0.3f)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    "❌ $error",
                    color = CriticalRed,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(12.dp)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        // Start button
        Button(
            onClick = { viewModel.startRecon() },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            enabled = state.domain.isNotBlank() && state.scopeConfirmed,
            colors = ButtonDefaults.buttonColors(
                containerColor = BountyGreen,
                disabledContainerColor = BountyGreenDim.copy(alpha = 0.3f)
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                "⚡ Launch Recon Scan",
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Warning
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1A0A00)),
            border = BorderStroke(1.dp, HighOrange.copy(alpha = 0.3f)),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(
                text = "⚠\uFE0F Scanning may take 2-5 minutes depending on target size. All scanning happens on the backend server.",
                color = HighOrange,
                fontSize = 12.sp,
                modifier = Modifier.padding(12.dp)
            )
        }
    }
}

@Composable
private fun ToolStatus(name: String, isAvailable: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            if (isAvailable) "✅" else "❌",
            fontSize = 16.sp
        )
        Text(
            name,
            color = if (isAvailable) LowGreen else CriticalRed,
            fontSize = 10.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun ScanningView(state: ReconUiState) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        LoadingAnimation(
            message = "Scanning ${state.domain}..."
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Phase indicators
        state.scanPhases.forEachIndexed { index, phase ->
            ReconPhaseIndicator(
                phase = phase,
                isActive = index == state.currentPhaseIndex,
                isComplete = index < state.currentPhaseIndex,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        TerminalLoadingText(
            lines = listOf(
                "Connecting to backend...",
                "Running ${state.scanPhase}...",
                "Domain: ${state.domain}",
                "Program: ${state.programName}"
            )
        )
    }
}

@Composable
private fun ReconResultView(
    state: ReconUiState,
    navController: NavController
) {
    val result = state.result ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        // Summary header
        Text(
            "✅ Scan Complete",
            color = BountyGreen,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace
        )
        Text(
            result.domain,
            color = BountyGray,
            fontSize = 13.sp,
            fontFamily = FontFamily.Monospace
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Stats cards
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

        // Vulnerabilities
        if (result.vulnerabilities.isNotEmpty()) {
            Text(
                "Vulnerabilities Found",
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

        Spacer(modifier = Modifier.height(16.dp))

        // AI Analysis summary
        state.aiAnalysis?.let { ai ->
            Card(
                colors = CardDefaults.cardColors(containerColor = BountyCard),
                border = BorderStroke(1.dp, InfoBlue.copy(alpha = 0.3f)),
                shape = RoundedCornerShape(10.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        "\uD83E\uDD16 AI Analysis",
                        color = InfoBlue,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    // Model badges
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        ai.modelsUsed.forEach { model ->
                            AIModelBadge(model = model)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        "${ai.totalVulnsAnalyzed} vulns analyzed",
                        color = BountyGray,
                        fontSize = 12.sp
                    )

                    if (ai.readyToSubmit) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = BountyGreen.copy(alpha = 0.1f),
                            border = BorderStroke(1.dp, BountyGreen.copy(alpha = 0.3f))
                        ) {
                            Text(
                                "✅ Report ready to submit",
                                color = BountyGreen,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Subdomains list
        if (result.subdomains.isNotEmpty()) {
            Card(
                colors = CardDefaults.cardColors(containerColor = BountyCard),
                border = BorderStroke(1.dp, BountyBorder),
                shape = RoundedCornerShape(10.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        "\uD83C\uDF10 Subdomains (${result.subdomains.size})",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    result.subdomains.take(20).forEach { sub ->
                        Text(
                            sub,
                            color = InfoBlue,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace,
                            modifier = Modifier.padding(vertical = 1.dp)
                        )
                    }
                    if (result.subdomains.size > 20) {
                        Text(
                            "... and ${result.subdomains.size - 20} more",
                            color = BountyGray,
                            fontSize = 11.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Action buttons
        Button(
            onClick = { navController.navigate("reports") },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = BountyGreenDim),
            shape = RoundedCornerShape(10.dp),
            contentPadding = PaddingValues(vertical = 14.dp)
        ) {
            Text(
                "\uD83D\uDCCB View Full Report",
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        }
    }
}
