package com.bountyai.ui.screens.ai

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bountyai.data.model.AIAnalysis
import com.bountyai.data.model.AIReport
import com.bountyai.data.remote.ReportDto
import com.bountyai.data.repository.ReportRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AIUiState(
    val domain: String = "",
    val programName: String = "",
    val vulnerabilityType: String = "",
    val isAnalyzing: Boolean = false,
    val error: String? = null,
    val analysis: AIAnalysis? = null,
    val generatedReport: ReportDto? = null,
    val currentModel: String = "",
    val modelsProcessed: Int = 0,
    val totalModels: Int = 3
)

@HiltViewModel
class AIViewModel @Inject constructor(
    private val repository: ReportRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AIUiState())
    val uiState: StateFlow<AIUiState> = _uiState.asStateFlow()

    fun updateDomain(domain: String) {
        _uiState.update { it.copy(domain = domain) }
    }

    fun updateProgramName(name: String) {
        _uiState.update { it.copy(programName = name) }
    }

    fun updateVulnerabilityType(type: String) {
        _uiState.update { it.copy(vulnerabilityType = type) }
    }

    fun runAIAnalysis() {
        val state = _uiState.value
        if (state.domain.isBlank()) {
            _uiState.update { it.copy(error = "Please enter a domain") }
            return
        }

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isAnalyzing = true,
                    error = null,
                    modelsProcessed = 0
                )
            }

            // Simulate multi-model processing
            val models = listOf("Groq Llama 3", "Google Gemini Flash", "Claude Sonnet")
            for ((index, model) in models.withIndex()) {
                _uiState.update {
                    it.copy(
                        currentModel = model,
                        modelsProcessed = index
                    )
                }
                kotlinx.coroutines.delay(800)
            }

            // Call actual API
            val vulnerability = mapOf<String, Any>(
                "name" to state.vulnerabilityType.ifEmpty { "General Assessment" },
                "severity" to "medium",
                "domain" to state.domain,
                "description" to "AI-powered vulnerability analysis"
            )

            repository.generateReport(
                vulnerability = vulnerability,
                chainAnalysis = "AI multi-model analysis requested",
                programName = state.programName,
                domain = state.domain
            ).onSuccess { reportDto ->
                _uiState.update {
                    it.copy(
                        isAnalyzing = false,
                        modelsProcessed = 3,
                        generatedReport = reportDto,
                        analysis = AIAnalysis(
                            aiTriage = "Multi-model AI analysis complete for ${state.domain}",
                            chainAnalysis = "Vulnerability chain analysis performed using 3 AI models",
                            report = AIReport(
                                fullReport = reportDto.fullReport,
                                sections = reportDto.sections,
                                program = state.programName,
                                domain = state.domain,
                                vulnerability = state.vulnerabilityType
                            ),
                            modelsUsed = models,
                            totalVulnsAnalyzed = 1,
                            readyToSubmit = reportDto.fullReport.isNotEmpty()
                        )
                    )
                }
            }.onFailure { e ->
                _uiState.update {
                    it.copy(
                        isAnalyzing = false,
                        error = e.message ?: "AI analysis failed"
                    )
                }
            }
        }
    }

    fun clearResults() {
        _uiState.update {
            it.copy(
                analysis = null,
                generatedReport = null,
                error = null
            )
        }
    }
}
