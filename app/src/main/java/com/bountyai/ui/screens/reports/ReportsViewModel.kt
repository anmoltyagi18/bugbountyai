package com.bountyai.ui.screens.reports

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bountyai.data.model.Report
import com.bountyai.data.remote.ReportDto
import com.bountyai.data.repository.ReportRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ReportsUiState(
    val reports: List<Report> = emptyList(),
    val selectedReport: Report? = null,
    val isLoading: Boolean = false,
    val isGenerating: Boolean = false,
    val error: String? = null,
    val generatedReport: ReportDto? = null,
    val filterSeverity: String = "all"
)

@HiltViewModel
class ReportsViewModel @Inject constructor(
    private val repository: ReportRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ReportsUiState())
    val uiState: StateFlow<ReportsUiState> = _uiState.asStateFlow()

    // In-memory report storage (in a real app, this would use Room DB)
    private val _reportStore = mutableListOf<Report>()
    private var nextId = 1

    fun generateReport(
        vulnerability: Map<String, Any>,
        chainAnalysis: String,
        programName: String,
        domain: String
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isGenerating = true, error = null) }

            repository.generateReport(
                vulnerability = vulnerability,
                chainAnalysis = chainAnalysis,
                programName = programName,
                domain = domain
            ).onSuccess { reportDto ->
                val report = Report(
                    id = nextId++,
                    title = "${reportDto.vulnerability.ifEmpty { "Security Finding" }} - $domain",
                    program = reportDto.program.ifEmpty { programName },
                    domain = reportDto.domain.ifEmpty { domain },
                    severity = vulnerability["severity"]?.toString() ?: "medium",
                    vulnerability = reportDto.vulnerability,
                    fullReport = reportDto.fullReport,
                    status = "draft",
                    createdAt = java.text.SimpleDateFormat(
                        "yyyy-MM-dd HH:mm",
                        java.util.Locale.getDefault()
                    ).format(java.util.Date()),
                    sections = reportDto.sections
                )
                _reportStore.add(0, report)
                _uiState.update {
                    it.copy(
                        isGenerating = false,
                        generatedReport = reportDto,
                        reports = _reportStore.toList()
                    )
                }
            }.onFailure { e ->
                _uiState.update {
                    it.copy(
                        isGenerating = false,
                        error = e.message ?: "Failed to generate report"
                    )
                }
            }
        }
    }

    fun selectReport(report: Report) {
        _uiState.update { it.copy(selectedReport = report) }
    }

    fun clearSelectedReport() {
        _uiState.update { it.copy(selectedReport = null) }
    }

    fun filterBySeverity(severity: String) {
        _uiState.update {
            it.copy(
                filterSeverity = severity,
                reports = if (severity == "all") {
                    _reportStore.toList()
                } else {
                    _reportStore.filter { r -> r.severity.equals(severity, ignoreCase = true) }
                }
            )
        }
    }

    fun deleteReport(reportId: Int) {
        _reportStore.removeAll { it.id == reportId }
        _uiState.update {
            it.copy(
                reports = _reportStore.toList(),
                selectedReport = if (it.selectedReport?.id == reportId) null else it.selectedReport
            )
        }
    }
}
