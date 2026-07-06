package com.bountyai.ui.screens.programs

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.bountyai.ui.components.LoadingAnimation
import com.bountyai.ui.components.ProgramCard
import com.bountyai.ui.navigation.Screen
import com.bountyai.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgramsScreen(
    navController: NavController,
    viewModel: ProgramsViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val platforms = listOf("all", "hackerone", "bugcrowd", "intigriti", "yeswehack")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BountyDark)
    ) {
        // Top bar
        TopAppBar(
            title = {
                Column {
                    Text(
                        "\uD83C\uDFAF Bug Bounty Programs",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "${state.total} programs from 4 platforms",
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
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = BountyCard
            )
        )

        // Search bar
        OutlinedTextField(
            value = state.searchQuery,
            onValueChange = viewModel::updateSearch,
            placeholder = { Text("Search programs...", color = BountyGray) },
            leadingIcon = {
                Icon(Icons.Default.Search, null, tint = BountyGray)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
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

        // Platform filter chips
        LazyRow(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(platforms) { platform ->
                FilterChip(
                    selected = state.selectedPlatform == platform,
                    onClick = { viewModel.updatePlatform(platform) },
                    label = {
                        Text(
                            platform.replaceFirstChar { it.uppercase() },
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
                        selected = state.selectedPlatform == platform
                    )
                )
            }
        }

        // Bounty filter
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(0.0, 1000.0, 5000.0, 10000.0).forEach { amount ->
                FilterChip(
                    selected = state.minBounty == amount,
                    onClick = { viewModel.updateMinBounty(amount) },
                    label = {
                        Text(
                            if (amount == 0.0) "Any" else "$${amount.toInt() / 1000}K+",
                            fontSize = 11.sp
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = InfoBlue.copy(alpha = 0.2f),
                        selectedLabelColor = InfoBlue,
                        containerColor = BountyCard,
                        labelColor = BountyGray
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        borderColor = BountyBorder,
                        selectedBorderColor = InfoBlue.copy(alpha = 0.5f),
                        enabled = true,
                        selected = state.minBounty == amount
                    )
                )
            }
        }

        // Content
        when {
            state.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    LoadingAnimation(message = "Loading programs...")
                }
            }

            state.error != null -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("❌", fontSize = 40.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            state.error ?: "Unknown error",
                            color = CriticalRed,
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { viewModel.loadPrograms() },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BountyGreenDim
                            )
                        ) {
                            Text("Retry", color = Color.Black)
                        }
                    }
                }
            }

            state.programs.isEmpty() -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "No programs found",
                        color = BountyGray,
                        fontSize = 14.sp
                    )
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.programs) { program ->
                        ProgramCard(
                            program = program,
                            onStartRecon = { p ->
                                navController.navigate(
                                    Screen.Recon.createRoute(
                                        domain = p.url,
                                        program = p.name
                                    )
                                )
                            },
                            onViewProgram = { p ->
                                navController.navigate(
                                    Screen.ProgramDetail.createRoute(
                                        handle = p.handle,
                                        name = p.name
                                    )
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}
