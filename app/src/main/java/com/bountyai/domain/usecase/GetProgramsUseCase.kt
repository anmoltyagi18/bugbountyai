package com.bountyai.domain.usecase

import com.bountyai.data.model.Program
import com.bountyai.data.repository.ProgramRepository
import javax.inject.Inject

class GetProgramsUseCase @Inject constructor(
    private val repository: ProgramRepository
) {
    suspend operator fun invoke(
        platform: String = "all",
        minBounty: Double = 0.0,
        sortBy: String = "max_bounty",
        search: String = ""
    ): Result<Pair<Int, List<Program>>> {
        return repository.getPrograms(platform, minBounty, sortBy, search)
    }
}
