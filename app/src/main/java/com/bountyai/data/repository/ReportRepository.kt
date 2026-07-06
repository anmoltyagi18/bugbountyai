package com.bountyai.data.repository

import com.bountyai.data.remote.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReportRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun generateReport(
        vulnerability: Map<String, Any>,
        chainAnalysis: String,
        programName: String,
        domain: String
    ): Result<ReportDto> {
        return try {
            val request = ReportRequest(
                vulnerability = vulnerability,
                chainAnalysis = chainAnalysis,
                programName = programName,
                domain = domain
            )
            val response = apiService.generateReport(request)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Report generation failed: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createPaymentOrder(plan: String): Result<PaymentOrderResponse> {
        return try {
            val response = apiService.createPaymentOrder(plan)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Payment failed: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun verifyPayment(data: Map<String, String>): Result<Map<String, String>> {
        return try {
            val response = apiService.verifyPayment(data)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Verification failed: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
