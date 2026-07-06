package com.bountyai.data.repository

import com.bountyai.data.model.Program
import com.bountyai.data.remote.ApiService
import com.bountyai.data.remote.ProgramStatsResponse
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProgramRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun getPrograms(
        platform: String = "all",
        minBounty: Double = 0.0,
        sortBy: String = "max_bounty",
        search: String = ""
    ): Result<Pair<Int, List<Program>>> {
        return try {
            val response = apiService.getPrograms(platform, minBounty, sortBy, search)
            if (response.isSuccessful) {
                val body = response.body()!!
                Result.success(body.total to body.programs)
            } else {
                Result.failure(Exception("API error: ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getProgramStats(): Result<ProgramStatsResponse> {
        return try {
            val response = apiService.getProgramStats()
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("API error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
