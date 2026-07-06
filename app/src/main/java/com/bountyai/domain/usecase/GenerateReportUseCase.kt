package com.bountyai.domain.usecase

import com.bountyai.data.remote.ReportDto
import com.bountyai.data.repository.ReportRepository
import javax.inject.Inject

class GenerateReportUseCase @Inject constructor(
    private val repository: ReportRepository
) {
    suspend operator fun invoke(
        vulnerability: Map<String, Any>,
        chainAnalysis: String,
        programName: String,
        domain: String
    ): Result<ReportDto> {
        return repository.generateReport(vulnerability, chainAnalysis, programName, domain)
    }
}
