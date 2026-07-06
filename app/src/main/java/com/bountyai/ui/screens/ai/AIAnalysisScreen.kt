package com.bountyai.ui.screens.ai

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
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
fun AIAnalysisScreen(
    navController: NavController,
    viewModel: AIViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val clipboardManager = LocalClipboardManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BountyDark)
    ) {
        TopAppBar(
            title = {
                Text(
                    "\uD83E\uDD16 AI Analysis",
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

        when {
            state.isAnalyzing -> {
                AIProcessingView(state = state)
            }

            state.analysis != null -> {
                AIResultsView(
                    state = state,
                    clipboardManager = clipboardManager,
                    onClearResults = { viewModel.clearResults() }
                )
            }

            else -> {
                AIInputForm(
                    state = state,
                    viewModel = viewModel
                )
            }
        }
    }
}

@Composable
private fun AIInputForm(
    state: AIUiState,
    viewModel: AIViewModel
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        // AI Models info
        Card(
            colors = CardDefaults.cardColors(containerColor = BountyCard),
            border = BorderStroke(1.dp, InfoBlue.copy(alpha = 0.3f)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    "\uD83E\uDDE0 Multi-Model AI Engine",
                    color = InfoBlue,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "3 AI models analyze your findings simultaneously for maximum accuracy:",
                    color = BountyGray,
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    AIModelBadge(model = "Groq")
                    AIModelBadge(model = "Gemini")
                    AIModelBadge(model = "Claude")
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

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

        Spacer(modifier = Modifier.height(14.dp))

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

        Spacer(modifier = Modifier.height(14.dp))

        // Vulnerability type
        Text(
            "Vulnerability Type (Optional)",
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(6.dp))

        val vulnTypes = listOf("XSS", "SQL Injection", "SSRF", "IDOR", "RCE", "CSRF", "Open Redirect")

        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            vulnTypes.forEach { type ->
                FilterChip(
                    selected = state.vulnerabilityType == type,
                    onClick = {
                        viewModel.updateVulnerabilityType(
                            if (state.vulnerabilityType == type) "" else type
                        )
                    },
                    label = { Text(type, fontSize = 12.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = CriticalRed.copy(alpha = 0.2f),
                        selectedLabelColor = CriticalRed,
                        containerColor = BountyCard,
                        labelColor = BountyGray
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        borderColor = BountyBorder,
                        selectedBorderColor = CriticalRed.copy(alpha = 0.5f),
                        enabled = true,
                        selected = state.vulnerabilityType == type
                    )
                )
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

        // Analysis capabilities
        Card(
            colors = CardDefaults.cardColors(containerColor = BountyCard),
            border = BorderStroke(1.dp, BountyBorder),
            shape = RoundedCornerShape(10.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    "AI Capabilities",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(8.dp))

                val capabilities = listOf(
                    "⚡" to "Vulnerability triage & severity assessment",
                    "\uD83D\uDD17" to "Attack chain detection",
                    "\uD83D\uDCDD" to "Professional HackerOne report generation",
                    "\uD83C\uDFAF" to "False positive detection",
                    "\uD83D\uDCA1" to "Exploitation strategy suggestions"
                )

                capabilities.forEach { (emoji, text) ->
                    Row(
                        modifier = Modifier.padding(vertical = 3.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(emoji, fontSize = 14.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text, color = BountyGray, fontSize = 12.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Launch button
        Button(
            onClick = { viewModel.runAIAnalysis() },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            enabled = state.domain.isNotBlank(),
            colors = ButtonDefaults.buttonColors(
                containerColor = InfoBlue,
                disabledContainerColor = InfoBlue.copy(alpha = 0.3f)
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                "\uD83E\uDD16 Run AI Analysis",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
    }
}

@Composable
private fun AIProcessingView(state: AIUiState) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        LoadingAnimation(
            message = "AI analyzing ${state.domain}..."
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Model progress
        Text(
            "Processing with AI Models",
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(12.dp))

        val models = listOf(
            "Groq Llama 3" to Color(0xFFFF6B35),
            "Google Gemini Flash" to Color(0xFF4285F4),
            "Claude Sonnet" to Color(0xFFD4856A)
        )

        models.forEachIndexed { index, (model, color) ->
            val isActive = index == state.modelsProcessed
            val isComplete = index < state.modelsProcessed

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isActive) color.copy(alpha = 0.1f)
                    else BountyCard
                ),
                border = BorderStroke(
                    1.dp,
                    if (isActive) color.copy(alpha = 0.5f)
                    else if (isComplete) BountyGreenDim.copy(alpha = 0.3f)
                    else BountyBorder
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = when {
                            isComplete -> "✅"
                            isActive -> "⏳"
                            else -> "⬜"
                        },
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = model,
                        color = when {
                            isActive -> color
                            isComplete -> BountyGreenDim
                            else -> BountyGray
                        },
                        fontSize = 14.sp,
                        fontWeight = if (isActive) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Progress bar
        LinearProgressIndicator(
            progress = { state.modelsProcessed.toFloat() / state.totalModels.toFloat() },
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp),
            color = BountyGreen,
            trackColor = BountyBorder,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            "${state.modelsProcessed}/${state.totalModels} models complete",
            color = BountyGray,
            fontSize = 12.sp
        )
    }
}

@Composable
private fun AIResultsView(
    state: AIUiState,
    clipboardManager: androidx.compose.ui.platform.ClipboardManager,
    onClearResults: () -> Unit
) {
    val analysis = state.analysis ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        // Success header
        Card(
            colors = CardDefaults.cardColors(containerColor = BountyCard),
            border = BorderStroke(1.dp, BountyGreen.copy(alpha = 0.3f)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    "✅ AI Analysis Complete",
                    color = BountyGreen,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "${analysis.totalVulnsAnalyzed} findings analyzed by ${analysis.modelsUsed.size} AI models",
                    color = BountyGray,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    analysis.modelsUsed.forEach { model ->
                        AIModelBadge(model = model)
                    }
                }

                if (analysis.readyToSubmit) {
                    Spacer(modifier = Modifier.height(10.dp))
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

        Spacer(modifier = Modifier.height(16.dp))

        // AI Triage
        if (analysis.aiTriage.isNotEmpty()) {
            SectionCard(
                title = "⚡ AI Triage",
                content = analysis.aiTriage,
                borderColor = InfoBlue
            )
            Spacer(modifier = Modifier.height(10.dp))
        }

        // Chain Analysis
        if (analysis.chainAnalysis.isNotEmpty()) {
            SectionCard(
                title = "\uD83D\uDD17 Chain Analysis",
                content = analysis.chainAnalysis,
                borderColor = HighOrange
            )
            Spacer(modifier = Modifier.height(10.dp))
        }

        // Report sections
        if (analysis.report.sections.isNotEmpty()) {
            Text(
                "\uD83D\uDCC4 Report Sections",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(8.dp))

            analysis.report.sections.forEach { (title, content) ->
                var expanded by remember { mutableStateOf(false) }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp)
                        .clickable { expanded = !expanded },
                    colors = CardDefaults.cardColors(containerColor = BountyCard),
                    border = BorderStroke(1.dp, BountyBorder),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                title.replace("_", " ").replaceFirstChar { it.uppercase() },
                                color = BountyGreen,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                if (expanded) "▲" else "▼",
                                color = BountyGray,
                                fontSize = 12.sp
                            )
                        }
                        if (expanded) {
                            Spacer(modifier = Modifier.height(8.dp))
                            HorizontalDivider(color = BountyBorder, thickness = 0.5.dp)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                content,
                                color = Color.White.copy(alpha = 0.85f),
                                fontSize = 11.sp,
                                fontFamily = FontFamily.Monospace,
                                lineHeight = 16.sp
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Full report
        if (analysis.report.fullReport.isNotEmpty()) {
            Text(
                "\uD83D\uDCDD Generated Report",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(8.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF0D0D0D)),
                border = BorderStroke(1.dp, BountyBorder),
                shape = RoundedCornerShape(8.dp)
            ) {
                SelectionContainer {
                    Text(
                        analysis.report.fullReport,
                        color = Color.White.copy(alpha = 0.85f),
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Monospace,
                        lineHeight = 16.sp,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Action buttons
        Button(
            onClick = {
                clipboardManager.setText(AnnotatedString(analysis.report.fullReport))
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = BountyGreenDim),
            shape = RoundedCornerShape(10.dp),
            contentPadding = PaddingValues(vertical = 14.dp)
        ) {
            Icon(
                Icons.Default.ContentCopy,
                contentDescription = null,
                tint = Color.Black,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                "Copy Report",
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = onClearResults,
            modifier = Modifier.fillMaxWidth(),
            border = BorderStroke(1.dp, InfoBlue),
            shape = RoundedCornerShape(10.dp),
            contentPadding = PaddingValues(vertical = 14.dp)
        ) {
            Text(
                "\uD83D\uDD04 Run New Analysis",
                color = InfoBlue,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun SectionCard(
    title: String,
    content: String,
    borderColor: Color
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = BountyCard),
        border = BorderStroke(1.dp, borderColor.copy(alpha = 0.3f)),
        shape = RoundedCornerShape(10.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                title,
                color = borderColor,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                content,
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 12.sp,
                fontFamily = FontFamily.Monospace,
                lineHeight = 18.sp
            )
        }
    }
}
