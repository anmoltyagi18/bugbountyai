package com.bountyai.data.model

data class Report(
    val id: Int = 0,
    val title: String = "",
    val program: String = "",
    val domain: String = "",
    val severity: String = "",
    val vulnerability: String = "",
    val fullReport: String = "",
    val status: String = "draft",
    val createdAt: String = "",
    val sections: Map<String, String> = emptyMap()
)
