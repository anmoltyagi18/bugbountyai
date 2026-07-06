package com.bountyai.ui.screens.recon;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0002\u0010\u0014J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0006H\u00c6\u0003J\t\u0010+\u001a\u00020\u0006H\u00c6\u0003J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u00c6\u0003J\t\u0010.\u001a\u00020\fH\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003J\u0085\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u00c6\u0001J\u0013\u00102\u001a\u00020\u00062\b\u00103\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00104\u001a\u00020\fH\u00d6\u0001J\t\u00105\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%\u00a8\u00066"}, d2 = {"Lcom/bountyai/ui/screens/recon/ReconUiState;", "", "domain", "", "programName", "scopeConfirmed", "", "isScanning", "scanPhase", "scanPhases", "", "currentPhaseIndex", "", "result", "Lcom/bountyai/data/model/ReconResult;", "aiAnalysis", "Lcom/bountyai/data/model/AIAnalysis;", "error", "toolsStatus", "Lcom/bountyai/data/remote/ToolsStatusResponse;", "(Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/util/List;ILcom/bountyai/data/model/ReconResult;Lcom/bountyai/data/model/AIAnalysis;Ljava/lang/String;Lcom/bountyai/data/remote/ToolsStatusResponse;)V", "getAiAnalysis", "()Lcom/bountyai/data/model/AIAnalysis;", "getCurrentPhaseIndex", "()I", "getDomain", "()Ljava/lang/String;", "getError", "()Z", "getProgramName", "getResult", "()Lcom/bountyai/data/model/ReconResult;", "getScanPhase", "getScanPhases", "()Ljava/util/List;", "getScopeConfirmed", "getToolsStatus", "()Lcom/bountyai/data/remote/ToolsStatusResponse;", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
public final class ReconUiState {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String domain = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String programName = null;
    private final boolean scopeConfirmed = false;
    private final boolean isScanning = false;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String scanPhase = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> scanPhases = null;
    private final int currentPhaseIndex = 0;
    @org.jetbrains.annotations.Nullable()
    private final com.bountyai.data.model.ReconResult result = null;
    @org.jetbrains.annotations.Nullable()
    private final com.bountyai.data.model.AIAnalysis aiAnalysis = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    @org.jetbrains.annotations.Nullable()
    private final com.bountyai.data.remote.ToolsStatusResponse toolsStatus = null;
    
    public ReconUiState(@org.jetbrains.annotations.NotNull()
    java.lang.String domain, @org.jetbrains.annotations.NotNull()
    java.lang.String programName, boolean scopeConfirmed, boolean isScanning, @org.jetbrains.annotations.NotNull()
    java.lang.String scanPhase, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> scanPhases, int currentPhaseIndex, @org.jetbrains.annotations.Nullable()
    com.bountyai.data.model.ReconResult result, @org.jetbrains.annotations.Nullable()
    com.bountyai.data.model.AIAnalysis aiAnalysis, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.Nullable()
    com.bountyai.data.remote.ToolsStatusResponse toolsStatus) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDomain() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getProgramName() {
        return null;
    }
    
    public final boolean getScopeConfirmed() {
        return false;
    }
    
    public final boolean isScanning() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getScanPhase() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getScanPhases() {
        return null;
    }
    
    public final int getCurrentPhaseIndex() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.bountyai.data.model.ReconResult getResult() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.bountyai.data.model.AIAnalysis getAiAnalysis() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.bountyai.data.remote.ToolsStatusResponse getToolsStatus() {
        return null;
    }
    
    public ReconUiState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.bountyai.data.remote.ToolsStatusResponse component11() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    public final boolean component3() {
        return false;
    }
    
    public final boolean component4() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component6() {
        return null;
    }
    
    public final int component7() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.bountyai.data.model.ReconResult component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.bountyai.data.model.AIAnalysis component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.bountyai.ui.screens.recon.ReconUiState copy(@org.jetbrains.annotations.NotNull()
    java.lang.String domain, @org.jetbrains.annotations.NotNull()
    java.lang.String programName, boolean scopeConfirmed, boolean isScanning, @org.jetbrains.annotations.NotNull()
    java.lang.String scanPhase, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> scanPhases, int currentPhaseIndex, @org.jetbrains.annotations.Nullable()
    com.bountyai.data.model.ReconResult result, @org.jetbrains.annotations.Nullable()
    com.bountyai.data.model.AIAnalysis aiAnalysis, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.Nullable()
    com.bountyai.data.remote.ToolsStatusResponse toolsStatus) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}