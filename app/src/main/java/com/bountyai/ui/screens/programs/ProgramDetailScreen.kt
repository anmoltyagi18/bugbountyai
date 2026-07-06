package com.bountyai.ui.screens.programs

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.bountyai.ui.components.PlatformBadge
import com.bountyai.ui.navigation.Screen
import com.bountyai.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgramDetailScreen(
    navController: NavController,
    handle: String,
    name: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BountyDark)
    ) {
        TopAppBar(
            title = {
                Text(
                    "Program Details",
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
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = BountyCard
            )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            // Program header card
            Card(
                colors = CardDefaults.cardColors(containerColor = BountyCard),
                border = BorderStroke(1.dp, BountyBorder),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    PlatformBadge(platform = handle)
                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = name.replace("_", "/"),
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Handle: $handle",
                        color = BountyGray,
                        fontSize = 13.sp,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Info cards
            InfoRow(label = "Platform", value = handle.replaceFirstChar { it.uppercase() })
            InfoRow(label = "Handle", value = handle)
            InfoRow(label = "Status", value = "Active")

            Spacer(modifier = Modifier.height(24.dp))

            // Action buttons
            Button(
                onClick = {
                    navController.navigate(
                        Screen.Recon.createRoute(domain = "", program = name)
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = BountyGreenDim),
                shape = RoundedCornerShape(10.dp),
                contentPadding = PaddingValues(vertical = 14.dp)
            ) {
                Text(
                    "\uD83D\uDD0D Start Recon on this Program",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = { navController.navigate(Screen.AIAnalysis.route) },
                modifier = Modifier.fillMaxWidth(),
                border = BorderStroke(1.dp, InfoBlue),
                shape = RoundedCornerShape(10.dp),
                contentPadding = PaddingValues(vertical = 14.dp)
            ) {
                Text(
                    "\uD83E\uDD16 AI Analysis",
                    color = InfoBlue,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Scope warning
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1A0A00)),
                border = BorderStroke(1.dp, HighOrange.copy(alpha = 0.3f)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "⚠\uFE0F Always confirm your target domain is within the program's authorized scope before starting any scan.",
                    color = HighOrange,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = BountyGray, fontSize = 13.sp)
        Text(
            value,
            color = Color.White,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            fontFamily = FontFamily.Monospace
        )
    }
    HorizontalDivider(color = BountyBorder, thickness = 0.5.dp)
}
