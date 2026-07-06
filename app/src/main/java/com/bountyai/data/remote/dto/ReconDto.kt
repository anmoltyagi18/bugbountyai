package com.bountyai.data.remote.dto

import com.bountyai.data.model.*
import com.google.gson.annotations.SerializedName

data class ReconDto(
    val domain: String = "",
    val subdomains: List<String> = emptyList(),
    @SerializedName("alive_hosts") val aliveHosts: List<AliveHostDto> = emptyList(),
    @SerializedName("open_ports") val openPorts: List<PortDto> = emptyList(),
    val vulnerabilities: List<VulnDto> = emptyList(),
    @SerializedName("total_findings") val totalFindings: Int = 0,
    val error: String? = null
) {
    fun toDomain(): ReconResult = ReconResult(
        domain = domain,
        subdomains = subdomains,
        aliveHosts = aliveHosts.map { it.toDomain() },
        openPorts = openPorts.map { it.toDomain() },
        vulnerabilities = vulnerabilities.map { it.toDomain() },
        totalFindings = totalFindings,
        error = error
    )
}

data class AliveHostDto(
    val url: String = "",
    @SerializedName("status_code") val statusCode: Int = 0,
    val title: String = "",
    val tech: List<String> = emptyList()
) {
    fun toDomain(): AliveHost = AliveHost(url, statusCode, title, tech)
}

data class PortDto(
    val port: String = "",
    val state: String = "",
    val service: String = "",
    val version: String = ""
) {
    fun toDomain(): Port = Port(port, state, service, version)
}

data class VulnDto(
    @SerializedName("template_id") val templateId: String = "",
    val name: String = "",
    val severity: String = "",
    val description: String = "",
    @SerializedName("matched_at") val matchedAt: String = "",
    @SerializedName("cvss_score") val cvssScore: String? = null,
    @SerializedName("cve_id") val cveId: List<String> = emptyList(),
    val reference: List<String> = emptyList()
) {
    fun toDomain(): Vulnerability = Vulnerability(
        templateId = templateId,
        name = name,
        severity = severity,
        description = description,
        matchedAt = matchedAt,
        cvssScore = cvssScore,
        cveId = cveId,
        reference = reference
    )
}
