package com.bountyai.data.model

data class ReconResult(
    val domain: String = "",
    val subdomains: List<String> = emptyList(),
    val aliveHosts: List<AliveHost> = emptyList(),
    val openPorts: List<Port> = emptyList(),
    val vulnerabilities: List<Vulnerability> = emptyList(),
    val totalFindings: Int = 0,
    val error: String? = null
)

data class AliveHost(
    val url: String = "",
    val statusCode: Int = 0,
    val title: String = "",
    val tech: List<String> = emptyList()
)

data class Port(
    val port: String = "",
    val state: String = "",
    val service: String = "",
    val version: String = ""
)

data class Vulnerability(
    val templateId: String = "",
    val name: String = "",
    val severity: String = "",
    val description: String = "",
    val matchedAt: String = "",
    val cvssScore: String? = null,
    val cveId: List<String> = emptyList(),
    val reference: List<String> = emptyList()
)

val Vulnerability.severityColor: Long
    get() = when (severity.lowercase()) {
        "critical" -> 0xFFFF0000
        "high" -> 0xFFFF6B00
        "medium" -> 0xFFFFAA00
        "low" -> 0xFF00AA00
        else -> 0xFF888888
    }
