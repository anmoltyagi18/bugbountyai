package com.bountyai.data.model

import com.google.gson.annotations.SerializedName

data class Program(
    val name: String = "",
    val handle: String = "",
    val platform: String = "",
    val url: String = "",
    @SerializedName("min_bounty") val minBounty: Double = 0.0,
    @SerializedName("max_bounty") val maxBounty: Double = 0.0,
    @SerializedName("offers_bounties") val offersBounties: Boolean = true,
    @SerializedName("response_time") val responseTimeHrs: Double = 0.0,
)

val Program.platformColor: Long
    get() = when (platform) {
        "hackerone" -> 0xFFFF6B35
        "bugcrowd" -> 0xFFFF4444
        "intigriti" -> 0xFF9B59B6
        "yeswehack" -> 0xFF27AE60
        else -> 0xFF3498DB
    }
