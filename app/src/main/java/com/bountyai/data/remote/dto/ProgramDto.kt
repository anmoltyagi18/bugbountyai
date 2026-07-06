package com.bountyai.data.remote.dto

import com.bountyai.data.model.Program
import com.google.gson.annotations.SerializedName

data class ProgramDto(
    val name: String = "",
    val handle: String = "",
    val platform: String = "",
    val url: String = "",
    @SerializedName("min_bounty") val minBounty: Double = 0.0,
    @SerializedName("max_bounty") val maxBounty: Double = 0.0,
    @SerializedName("offers_bounties") val offersBounties: Boolean = true,
    @SerializedName("response_time") val responseTimeHrs: Double = 0.0,
) {
    fun toDomain(): Program = Program(
        name = name,
        handle = handle,
        platform = platform,
        url = url,
        minBounty = minBounty,
        maxBounty = maxBounty,
        offersBounties = offersBounties,
        responseTimeHrs = responseTimeHrs
    )
}
