package com.bountyai.data.remote.dto

import com.bountyai.data.model.Report
import com.google.gson.annotations.SerializedName

data class ReportResponseDto(
    val id: Int = 0,
    val title: String = "",
    val program: String = "",
    val domain: String = "",
    val severity: String = "",
    val vulnerability: String = "",
    @SerializedName("full_report") val fullReport: String = "",
    val status: String = "draft",
    @SerializedName("created_at") val createdAt: String = "",
    val sections: Map<String, String> = emptyMap()
) {
    fun toDomain(): Report = Report(
        id = id,
        title = title,
        program = program,
        domain = domain,
        severity = severity,
        vulnerability = vulnerability,
        fullReport = fullReport,
        status = status,
        createdAt = createdAt,
        sections = sections
    )
}
