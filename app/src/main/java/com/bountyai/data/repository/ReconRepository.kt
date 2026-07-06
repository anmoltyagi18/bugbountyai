package com.bountyai.data.repository

import com.bountyai.data.remote.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReconRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun startRecon(
        domain: String,
        programName: String,
        scopeConfirmed: Boolean,
        runAi: Boolean = true
    ): Result<ReconResponse> {
        return try {
            val request = ReconRequest(
                domain = domain,
                programName = programName,
                scopeConfirmed = scopeConfirmed,
                runAi = runAi
            )
            val response = apiService.startRecon(request)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Recon failed: ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getToolsStatus(): Result<ToolsStatusResponse> {
        return try {
            val response = apiService.getToolsStatus()
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
