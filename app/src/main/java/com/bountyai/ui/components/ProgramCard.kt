package com.bountyai.ui.components

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bountyai.data.model.Program
import com.bountyai.ui.theme.*

@Composable
fun ProgramCard(
    program: Program,
    onStartRecon: (Program) -> Unit,
    onViewProgram: (Program) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onViewProgram(program) },
        colors = CardDefaults.cardColors(
            containerColor = BountyCard
        ),
        border = BorderStroke(1.dp, BountyBorder),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            // Top row: platform badge + bounty badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                PlatformBadge(platform = program.platform)
                if (program.offersBounties) {
                    BountyBadge()
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Program name
            Text(
                text = program.name,
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Max bounty
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Max: ",
                    color = BountyGray,
                    fontSize = 13.sp
                )
                Text(
                    text = "$${
                        program.maxBounty.toInt().let {
                            if (it >= 1000) "${it / 1000}K" else "$it"
                        }
                    }",
                    color = BountyGreen,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Start Recon button
            Button(
                onClick = { onStartRecon(program) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BountyGreenDim
                ),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                Text(
                    text = "\uD83D\uDD0D Start Recon",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
fun PlatformBadge(platform: String) {
    val (label, color) = when (platform) {
        "hackerone" -> "HackerOne" to HackerOneOrange
        "bugcrowd" -> "Bugcrowd" to BugcrowdRed
        "intigriti" -> "Intigriti" to IntigritiPurple
        "yeswehack" -> "YesWeHack" to YesWeHackGreen
        else -> platform.replaceFirstChar { it.uppercase() } to InfoBlue
    }
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = color.copy(alpha = 0.15f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.4f))
    ) {
        Text(
            text = label,
            color = color,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}

@Composable
fun BountyBadge() {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = BountyGreen.copy(alpha = 0.1f),
        border = BorderStroke(1.dp, BountyGreen.copy(alpha = 0.3f))
    ) {
        Text(
            text = "\uD83D\uDCB0 Pays",
            color = BountyGreen,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}
