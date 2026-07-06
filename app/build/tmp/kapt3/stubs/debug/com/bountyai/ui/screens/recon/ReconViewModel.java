package com.bountyai.ui.screens.recon;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0014H\u0002J\u0006\u0010\u0015\u001a\u00020\rJ\u0006\u0010\u0016\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0019R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u001c"}, d2 = {"Lcom/bountyai/ui/screens/recon/ReconViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/bountyai/data/repository/ReconRepository;", "(Lcom/bountyai/data/repository/ReconRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/bountyai/ui/screens/recon/ReconUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "checkToolsStatus", "", "mapAiAnalysis", "Lcom/bountyai/data/model/AIAnalysis;", "dto", "Lcom/bountyai/data/remote/AiAnalysisDto;", "mapReconData", "Lcom/bountyai/data/model/ReconResult;", "Lcom/bountyai/data/remote/ReconDataDto;", "startRecon", "toggleScopeConfirmed", "updateDomain", "domain", "", "updateProgramName", "name", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ReconViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.bountyai.data.repository.ReconRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.bountyai.ui.screens.recon.ReconUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.bountyai.ui.screens.recon.ReconUiState> uiState = null;
    
    @javax.inject.Inject()
    public ReconViewModel(@org.jetbrains.annotations.NotNull()
    com.bountyai.data.repository.ReconRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.bountyai.ui.screens.recon.ReconUiState> getUiState() {
        return null;
    }
    
    public final void updateDomain(@org.jetbrains.annotations.NotNull()
    java.lang.String domain) {
    }
    
    public final void updateProgramName(@org.jetbrains.annotations.NotNull()
    java.lang.String name) {
    }
    
    public final void toggleScopeConfirmed() {
    }
    
    public final void startRecon() {
    }
    
    private final void checkToolsStatus() {
    }
    
    private final com.bountyai.data.model.ReconResult mapReconData(com.bountyai.data.remote.ReconDataDto dto) {
        return null;
    }
    
    private final com.bountyai.data.model.AIAnalysis mapAiAnalysis(com.bountyai.data.remote.AiAnalysisDto dto) {
        return null;
    }
}