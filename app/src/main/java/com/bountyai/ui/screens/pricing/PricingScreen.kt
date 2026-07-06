package com.bountyai.ui.screens.pricing

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.bountyai.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PricingScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BountyDark)
    ) {
        TopAppBar(
            title = {
                Text(
                    "⚡ Upgrade to Pro",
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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            // Header
            Text(
                "Choose Your Plan",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                "Unlock unlimited recon scans & AI analysis",
                color = BountyGray,
                fontSize = 13.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Free Plan
            PlanCard(
                title = "Free",
                price = "\$0",
                period = "/forever",
                features = listOf(
                    "3 recon scans per day",
                    "5 AI analysis per day",
                    "Basic vulnerability reports",
                    "Community support"
                ),
                isPopular = false,
                buttonText = "Current Plan",
                buttonColor = BountyGray,
                enabled = false,
                onClick = {}
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Pro Monthly
            PlanCard(
                title = "Pro Monthly",
                price = "₹499",
                period = "/month",
                originalPrice = "₹999",
                features = listOf(
                    "Unlimited recon scans",
                    "Unlimited AI analysis",
                    "3 AI models (Groq + Gemini + Claude)",
                    "Professional HackerOne reports",
                    "Priority scanning queue",
                    "Attack chain detection",
                    "Export reports as PDF",
                    "Priority support"
                ),
                isPopular = true,
                buttonText = "Upgrade to Pro",
                buttonColor = BountyGreen,
                enabled = true,
                onClick = { /* Trigger Razorpay */ }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Pro Yearly
            PlanCard(
                title = "Pro Yearly",
                price = "₹3,999",
                period = "/year",
                originalPrice = "₹11,988",
                savingsTag = "Save 67%",
                features = listOf(
                    "Everything in Pro Monthly",
                    "2 months FREE",
                    "Early access to new features",
                    "Custom report templates",
                    "API access",
                    "Dedicated support"
                ),
                isPopular = false,
                buttonText = "Upgrade to Yearly",
                buttonColor = InfoBlue,
                enabled = true,
                onClick = { /* Trigger Razorpay */ }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Comparison table
            Text(
                "Feature Comparison",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(12.dp))

            val comparisons = listOf(
                Triple("Recon Scans", "3/day", "Unlimited"),
                Triple("AI Analysis", "5/day", "Unlimited"),
                Triple("AI Models", "1 (Groq)", "3 (Groq+Gemini+Claude)"),
                Triple("Report Quality", "Basic", "Professional"),
                Triple("Chain Analysis", "❌", "✅"),
                Triple("PDF Export", "❌", "✅"),
                Triple("API Access", "❌", "✅ (Yearly)"),
                Triple("Support", "Community", "Priority"),
            )

            Card(
                colors = CardDefaults.cardColors(containerColor = BountyCard),
                border = BorderStroke(1.dp, BountyBorder),
                shape = RoundedCornerShape(10.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    // Header row
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Feature",
                            color = BountyGray,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1.2f)
                        )
                        Text(
                            "Free",
                            color = BountyGray,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.weight(0.8f)
                        )
                        Text(
                            "Pro",
                            color = BountyGreen,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.weight(0.8f)
                        )
                    }

                    HorizontalDivider(color = BountyBorder, thickness = 0.5.dp)

                    comparisons.forEach { (feature, free, pro) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                feature,
                                color = Color.White,
                                fontSize = 11.sp,
                                modifier = Modifier.weight(1.2f)
                            )
                            Text(
                                free,
                                color = BountyGray,
                                fontSize = 11.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.weight(0.8f)
                            )
                            Text(
                                pro,
                                color = BountyGreen,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.weight(0.8f)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Money back guarantee
            Card(
                colors = CardDefaults.cardColors(containerColor = BountyGreen.copy(alpha = 0.05f)),
                border = BorderStroke(1.dp, BountyGreen.copy(alpha = 0.2f)),
                shape = RoundedCornerShape(10.dp)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("\uD83D\uDEE1\uFE0F", fontSize = 28.sp)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            "7-Day Money Back Guarantee",
                            color = BountyGreen,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Not satisfied? Get a full refund within 7 days, no questions asked.",
                            color = BountyGray,
                            fontSize = 11.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Payment security
            Text(
                "\uD83D\uDD12 Secured by Razorpay • UPI, Cards, Wallets accepted",
                color = BountyGray,
                fontSize = 11.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun PlanCard(
    title: String,
    price: String,
    period: String,
    originalPrice: String? = null,
    savingsTag: String? = null,
    features: List<String>,
    isPopular: Boolean,
    buttonText: String,
    buttonColor: Color,
    enabled: Boolean,
    onClick: () -> Unit
) {
    val borderColor = if (isPopular) BountyGreen else BountyBorder
    val borderWidth = if (isPopular) 2.dp else 1.dp

    Card(
        colors = CardDefaults.cardColors(containerColor = BountyCard),
        border = BorderStroke(borderWidth, borderColor.copy(alpha = if (isPopular) 0.6f else 1f)),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            // Popular badge + title
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    title,
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                if (isPopular) {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = BountyGreen.copy(alpha = 0.15f),
                        border = BorderStroke(1.dp, BountyGreen.copy(alpha = 0.4f))
                    ) {
                        Text(
                            "⭐ Popular",
                            color = BountyGreen,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
                savingsTag?.let { tag ->
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = CriticalRed.copy(alpha = 0.15f),
                        border = BorderStroke(1.dp, CriticalRed.copy(alpha = 0.4f))
                    ) {
                        Text(
                            "\uD83D\uDD25 $tag",
                            color = CriticalRed,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Price
            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    price,
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    period,
                    color = BountyGray,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
            }

            originalPrice?.let {
                Text(
                    it,
                    color = BountyGray,
                    fontSize = 14.sp,
                    textDecoration = TextDecoration.LineThrough
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = BountyBorder, thickness = 0.5.dp)
            Spacer(modifier = Modifier.height(16.dp))

            // Features
            features.forEach { feature ->
                Row(
                    modifier = Modifier.padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.Check,
                        contentDescription = null,
                        tint = if (isPopular || enabled) BountyGreen else BountyGray,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        feature,
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 13.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Button
            Button(
                onClick = onClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                enabled = enabled,
                colors = ButtonDefaults.buttonColors(
                    containerColor = buttonColor,
                    disabledContainerColor = buttonColor.copy(alpha = 0.3f)
                ),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    buttonText,
                    color = if (buttonColor == BountyGreen || buttonColor == BountyGray) Color.Black else Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
        }
    }
}
