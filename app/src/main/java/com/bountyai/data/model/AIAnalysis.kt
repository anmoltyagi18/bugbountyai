package com.bountyai.data.model

data class AIAnalysis(
    val aiTriage: String = "",
    val chainAnalysis: String = "",
    val report: AIReport = AIReport(),
    val modelsUsed: List<String> = emptyList(),
    val totalVulnsAnalyzed: Int = 0,
    val readyToSubmit: Boolean = false
)

data class AIReport(
    val fullReport: String = "",
    val sections: Map<String, String> = emptyMap(),
    val program: String = "",
    val domain: String = "",
    val vulnerability: String = ""
)
