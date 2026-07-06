package com.bountyai.data.remote

import com.bountyai.data.model.Program
import com.google.gson.annotations.SerializedName
import retrofit2.Response
import retrofit2.http.*

// ── DTOs ──────────────────────────────────────

data class ProgramsResponse(
    val total: Int,
    val programs: List<Program>
)

data class ProgramStatsResponse(
    @SerializedName("total_programs") val totalPrograms: Int,
    val platforms: Map<String, Int>,
    @SerializedName("avg_max_bounty") val avgMaxBounty: Double,
    @SerializedName("top_paying") val topPaying: List<Program>
)

data class ReconRequest(
    val domain: String,
    @SerializedName("program_name") val programName: String,
    @SerializedName("scope_confirmed") val scopeConfirmed: Boolean,
    @SerializedName("run_ai") val runAi: Boolean = true
)

data class ReconResponse(
    val recon: ReconDataDto,
    @SerializedName("ai_analysis") val aiAnalysis: AiAnalysisDto?
)

data class ReconDataDto(
    val domain: String = "",
    val subdomains: List<String> = emptyList(),
    @SerializedName("alive_hosts") val aliveHosts: List<Map<String, Any>> = emptyList(),
    @SerializedName("open_ports") val openPorts: List<Map<String, String>> = emptyList(),
    val vulnerabilities: List<Map<String, Any>> = emptyList(),
    @SerializedName("total_findings") val totalFindings: Int = 0,
    val error: String? = null
)

data class AiAnalysisDto(
    @SerializedName("ai_triage") val aiTriage: String = "",
    @SerializedName("chain_analysis") val chainAnalysis: String = "",
    val report: ReportDto = ReportDto(),
    @SerializedName("models_used") val modelsUsed: List<String> = emptyList(),
    @SerializedName("total_vulns_analyzed") val totalVulnsAnalyzed: Int = 0,
    @SerializedName("ready_to_submit") val readyToSubmit: Boolean = false
)

data class ReportDto(
    @SerializedName("full_report") val fullReport: String = "",
    val sections: Map<String, String> = emptyMap(),
    val program: String = "",
    val domain: String = "",
    val vulnerability: String = ""
)

data class ReportRequest(
    val vulnerability: Map<String, Any>,
    @SerializedName("chain_analysis") val chainAnalysis: String,
    @SerializedName("program_name") val programName: String,
    val domain: String
)

data class PaymentOrderRequest(val plan: String = "pro_monthly")

data class PaymentOrderResponse(
    @SerializedName("order_id") val orderId: String,
    val amount: Int,
    val plan: Map<String, Any>
)

data class ToolsStatusResponse(
    val subfinder: Boolean,
    val httpx: Boolean,
    val nuclei: Boolean,
    val nmap: Boolean
)

// ── API Service Interface ──────────────────────

interface ApiService {

    // Programs
    @GET("api/programs/")
    suspend fun getPrograms(
        @Query("platform") platform: String = "all",
        @Query("min_bounty") minBounty: Double = 0.0,
        @Query("sort_by") sortBy: String = "max_bounty",
        @Query("search") search: String = ""
    ): Response<ProgramsResponse>

    @GET("api/programs/stats")
    suspend fun getProgramStats(): Response<ProgramStatsResponse>

    // Recon
    @POST("api/recon/start")
    suspend fun startRecon(
        @Body request: ReconRequest
    ): Response<ReconResponse>

    @GET("api/recon/tools-status")
    suspend fun getToolsStatus(): Response<ToolsStatusResponse>

    // Reports
    @POST("api/reports/generate")
    suspend fun generateReport(
        @Body request: ReportRequest
    ): Response<ReportDto>

    // Payment
    @POST("api/payment/create-order")
    suspend fun createPaymentOrder(
        @Query("plan") plan: String = "pro_monthly"
    ): Response<PaymentOrderResponse>

    @POST("api/payment/verify")
    suspend fun verifyPayment(
        @Body data: Map<String, String>
    ): Response<Map<String, String>>

    // Health
    @GET("health")
    suspend fun health(): Response<Map<String, String>>
}
