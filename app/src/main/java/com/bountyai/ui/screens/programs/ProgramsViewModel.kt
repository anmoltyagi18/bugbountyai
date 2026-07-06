package com.bountyai.ui.screens.programs

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bountyai.data.model.Program
import com.bountyai.data.repository.ProgramRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProgramsUiState(
    val programs: List<Program> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val total: Int = 0,
    val selectedPlatform: String = "all",
    val searchQuery: String = "",
    val minBounty: Double = 0.0,
)

@HiltViewModel
class ProgramsViewModel @Inject constructor(
    private val repository: ProgramRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProgramsUiState())
    val uiState: StateFlow<ProgramsUiState> = _uiState.asStateFlow()

    init {
        loadPrograms()
    }

    fun loadPrograms(
        platform: String = _uiState.value.selectedPlatform,
        minBounty: Double = _uiState.value.minBounty,
        search: String = _uiState.value.searchQuery
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            repository.getPrograms(
                platform = platform,
                minBounty = minBounty,
                search = search
            ).onSuccess { (total, programs) ->
                _uiState.update {
                    it.copy(
                        programs = programs,
                        total = total,
                        isLoading = false,
                        selectedPlatform = platform
                    )
                }
            }.onFailure { e ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Unknown error"
                    )
                }
            }
        }
    }

    fun updateSearch(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        loadPrograms(search = query)
    }

    fun updatePlatform(platform: String) {
        loadPrograms(platform = platform)
    }

    fun updateMinBounty(amount: Double) {
        _uiState.update { it.copy(minBounty = amount) }
        loadPrograms(minBounty = amount)
    }
}
