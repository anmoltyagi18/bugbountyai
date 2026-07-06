package com.bountyai.domain.usecase

import com.bountyai.data.remote.ReconResponse
import com.bountyai.data.repository.ReconRepository
import javax.inject.Inject

class StartReconUseCase @Inject constructor(
    private val repository: ReconRepository
) {
    suspend operator fun invoke(
        domain: String,
        programName: String,
        scopeConfirmed: Boolean,
        runAi: Boolean = true
    ): Result<ReconResponse> {
        return repository.startRecon(domain, programName, scopeConfirmed, runAi)
    }
}
