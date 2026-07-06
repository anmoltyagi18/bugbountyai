package com.bountyai.data.model

data class User(
    val id: Int = 0,
    val email: String = "",
    val fullName: String = "",
    val isPaid: Boolean = false,
    val plan: String = "free",
    val reconCountToday: Int = 0,
    val aiCallsToday: Int = 0
)
