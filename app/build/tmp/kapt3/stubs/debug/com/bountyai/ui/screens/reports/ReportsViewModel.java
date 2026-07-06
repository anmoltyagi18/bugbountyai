package com.bountyai.ui.screens.reports;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017J2\u0010\u0018\u001a\u00020\u00122\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0017J\u000e\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0007R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006!"}, d2 = {"Lcom/bountyai/ui/screens/reports/ReportsViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/bountyai/data/repository/ReportRepository;", "(Lcom/bountyai/data/repository/ReportRepository;)V", "_reportStore", "", "Lcom/bountyai/data/model/Report;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/bountyai/ui/screens/reports/ReportsUiState;", "nextId", "", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "clearSelectedReport", "", "deleteReport", "reportId", "filterBySeverity", "severity", "", "generateReport", "vulnerability", "", "", "chainAnalysis", "programName", "domain", "selectReport", "report", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ReportsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.bountyai.data.repository.ReportRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.bountyai.ui.screens.reports.ReportsUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.bountyai.ui.screens.reports.ReportsUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.bountyai.data.model.Report> _reportStore = null;
    private int nextId = 1;
    
    @javax.inject.Inject()
    public ReportsViewModel(@org.jetbrains.annotations.NotNull()
    com.bountyai.data.repository.ReportRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.bountyai.ui.screens.reports.ReportsUiState> getUiState() {
        return null;
    }
    
    public final void generateReport(@org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, ? extends java.lang.Object> vulnerability, @org.jetbrains.annotations.NotNull()
    java.lang.String chainAnalysis, @org.jetbrains.annotations.NotNull()
    java.lang.String programName, @org.jetbrains.annotations.NotNull()
    java.lang.String domain) {
    }
    
    public final void selectReport(@org.jetbrains.annotations.NotNull()
    com.bountyai.data.model.Report report) {
    }
    
    public final void clearSelectedReport() {
    }
    
    public final void filterBySeverity(@org.jetbrains.annotations.NotNull()
    java.lang.String severity) {
    }
    
    public final void deleteReport(int reportId) {
    }
}