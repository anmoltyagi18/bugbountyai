package com.bountyai.ui.screens.recon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bountyai.data.model.*
import com.bountyai.data.remote.*
import com.bountyai.data.repository.ReconRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ReconUiState(
    val domain: String = "",
    val programName: String = "",
    val scopeConfirmed: Boolean = false,
    val isScanning: Boolean = false,
    val scanPhase: String = "",
    val scanPhases: List<String> = listOf(
        "Subdomain Enumeration",
        "HTTP Probing",
        "Port Scanning",
        "Vulnerability Scanning",
        "AI Analysis"
    ),
    val currentPhaseIndex: Int = -1,
    val result: ReconResult? = null,
    val aiAnalysis: AIAnalysis? = null,
    val error: String? = null,
    val toolsStatus: ToolsStatusResponse? = null
)

@HiltViewModel
class ReconViewModel @Inject constructor(
    private val repository: ReconRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ReconUiState())
    val uiState: StateFlow<ReconUiState> = _uiState.asStateFlow()

    init {
        checkToolsStatus()
    }

    fun updateDomain(domain: String) {
        _uiState.update { it.copy(domain = domain) }
    }

    fun updateProgramName(name: String) {
        _uiState.update { it.copy(programName = name) }
    }

    fun toggleScopeConfirmed() {
        _uiState.update { it.copy(scopeConfirmed = !it.scopeConfirmed) }
    }

    fun startRecon() {
        val state = _uiState.value
        if (state.domain.isBlank()) {
            _uiState.update { it.copy(error = "Please enter a domain") }
            return
        }
        if (!state.scopeConfirmed) {
            _uiState.update { it.copy(error = "Please confirm scope authorization") }
            return
        }

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isScanning = true,
                    error = null,
                    currentPhaseIndex = 0,
                    scanPhase = "Starting scan..."
                )
            }

            // Simulate phase progression
            for (i in 0 until 5) {
                _uiState.update {
                    it.copy(
                        currentPhaseIndex = i,
                        scanPhase = it.scanPhases[i]
                    )
                }
                if (i < 4) {
                    kotlinx.coroutines.delay(500)
                }
            }

            repository.startRecon(
                domain = state.domain,
                programName = state.programName,
                scopeConfirmed = true,
                runAi = true
            ).onSuccess { response ->
                val reconResult = mapReconData(response.recon)
                val aiResult = response.aiAnalysis?.let { mapAiAnalysis(it) }

                _uiState.update {
                    it.copy(
                        isScanning = false,
                        result = reconResult,
                        aiAnalysis = aiResult,
                        currentPhaseIndex = 5
                    )
                }
            }.onFailure { e ->
                _uiState.update {
                    it.copy(
                        isScanning = false,
                        error = e.message ?: "Scan failed"
                    )
                }
            }
        }
    }

    private fun checkToolsStatus() {
        viewModelScope.launch {
            repository.getToolsStatus().onSuccess { status ->
                _uiState.update { it.copy(toolsStatus = status) }
            }
        }
    }

    private fun mapReconData(dto: ReconDataDto): ReconResult {
        val aliveHosts = dto.aliveHosts.map { map ->
            AliveHost(
                url = map["url"]?.toString() ?: "",
                statusCode = (map["status_code"] as? Double)?.toInt() ?: 0,
                title = map["title"]?.toString() ?: "",
                tech = (map["tech"] as? List<*>)?.mapNotNull { it?.toString() } ?: emptyList()
            )
        }
        val ports = dto.openPorts.map { map ->
            Port(
                port = map["port"] ?: "",
                state = map["state"] ?: "",
                service = map["service"] ?: "",
                version = map["version"] ?: ""
            )
        }
        val vulns = dto.vulnerabilities.map { map ->
            Vulnerability(
                templateId = map["template_id"]?.toString() ?: "",
                name = map["name"]?.toString() ?: "",
                severity = map["severity"]?.toString() ?: "",
                description = map["description"]?.toString() ?: "",
                matchedAt = map["matched_at"]?.toString() ?: "",
                cvssScore = map["cvss_score"]?.toString(),
                cveId = (map["cve_id"] as? List<*>)?.mapNotNull { it?.toString() } ?: emptyList(),
                reference = (map["reference"] as? List<*>)?.mapNotNull { it?.toString() }
                    ?: emptyList()
            )
        }
        return ReconResult(
            domain = dto.domain,
            subdomains = dto.subdomains,
            aliveHosts = aliveHosts,
            openPorts = ports,
            vulnerabilities = vulns,
            totalFindings = dto.totalFindings,
            error = dto.error
        )
    }

    private fun mapAiAnalysis(dto: AiAnalysisDto): AIAnalysis {
        return AIAnalysis(
            aiTriage = dto.aiTriage,
            chainAnalysis = dto.chainAnalysis,
            report = AIReport(
                fullReport = dto.report.fullReport,
                sections = dto.report.sections,
                program = dto.report.program,
                domain = dto.report.domain,
                vulnerability = dto.report.vulnerability
            ),
            modelsUsed = dto.modelsUsed,
            totalVulnsAnalyzed = dto.totalVulnsAnalyzed,
            readyToSubmit = dto.readyToSubmit
        )
    }
}
