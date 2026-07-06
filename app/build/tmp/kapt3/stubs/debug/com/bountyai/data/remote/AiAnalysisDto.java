package com.bountyai.data.remote;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0006H\u00c6\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u00c6\u0003J\t\u0010\u001d\u001a\u00020\nH\u00c6\u0003J\t\u0010\u001e\u001a\u00020\fH\u00c6\u0003JK\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u00c6\u0001J\u0013\u0010 \u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020\nH\u00d6\u0001J\t\u0010#\u001a\u00020\u0003H\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006$"}, d2 = {"Lcom/bountyai/data/remote/AiAnalysisDto;", "", "aiTriage", "", "chainAnalysis", "report", "Lcom/bountyai/data/remote/ReportDto;", "modelsUsed", "", "totalVulnsAnalyzed", "", "readyToSubmit", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/bountyai/data/remote/ReportDto;Ljava/util/List;IZ)V", "getAiTriage", "()Ljava/lang/String;", "getChainAnalysis", "getModelsUsed", "()Ljava/util/List;", "getReadyToSubmit", "()Z", "getReport", "()Lcom/bountyai/data/remote/ReportDto;", "getTotalVulnsAnalyzed", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
public final class AiAnalysisDto {
    @com.google.gson.annotations.SerializedName(value = "ai_triage")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String aiTriage = null;
    @com.google.gson.annotations.SerializedName(value = "chain_analysis")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String chainAnalysis = null;
    @org.jetbrains.annotations.NotNull()
    private final com.bountyai.data.remote.ReportDto report = null;
    @com.google.gson.annotations.SerializedName(value = "models_used")
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> modelsUsed = null;
    @com.google.gson.annotations.SerializedName(value = "total_vulns_analyzed")
    private final int totalVulnsAnalyzed = 0;
    @com.google.gson.annotations.SerializedName(value = "ready_to_submit")
    private final boolean readyToSubmit = false;
    
    public AiAnalysisDto(@org.jetbrains.annotations.NotNull()
    java.lang.String aiTriage, @org.jetbrains.annotations.NotNull()
    java.lang.String chainAnalysis, @org.jetbrains.annotations.NotNull()
    com.bountyai.data.remote.ReportDto report, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> modelsUsed, int totalVulnsAnalyzed, boolean readyToSubmit) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getAiTriage() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getChainAnalysis() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.bountyai.data.remote.ReportDto getReport() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getModelsUsed() {
        return null;
    }
    
    public final int getTotalVulnsAnalyzed() {
        return 0;
    }
    
    public final boolean getReadyToSubmit() {
        return false;
    }
    
    public AiAnalysisDto() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.bountyai.data.remote.ReportDto component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component4() {
        return null;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final boolean component6() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.bountyai.data.remote.AiAnalysisDto copy(@org.jetbrains.annotations.NotNull()
    java.lang.String aiTriage, @org.jetbrains.annotations.NotNull()
    java.lang.String chainAnalysis, @org.jetbrains.annotations.NotNull()
    com.bountyai.data.remote.ReportDto report, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> modelsUsed, int totalVulnsAnalyzed, boolean readyToSubmit) {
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