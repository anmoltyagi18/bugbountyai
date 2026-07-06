package com.bountyai.ui.screens.reports;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000eJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\nH\u00c6\u0003J[\u0010 \u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\nH\u00c6\u0001J\u0013\u0010!\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\t\u0010%\u001a\u00020\nH\u00d6\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\r\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0014R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006&"}, d2 = {"Lcom/bountyai/ui/screens/reports/ReportsUiState;", "", "reports", "", "Lcom/bountyai/data/model/Report;", "selectedReport", "isLoading", "", "isGenerating", "error", "", "generatedReport", "Lcom/bountyai/data/remote/ReportDto;", "filterSeverity", "(Ljava/util/List;Lcom/bountyai/data/model/Report;ZZLjava/lang/String;Lcom/bountyai/data/remote/ReportDto;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getFilterSeverity", "getGeneratedReport", "()Lcom/bountyai/data/remote/ReportDto;", "()Z", "getReports", "()Ljava/util/List;", "getSelectedReport", "()Lcom/bountyai/data/model/Report;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class ReportsUiState {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.bountyai.data.model.Report> reports = null;
    @org.jetbrains.annotations.Nullable()
    private final com.bountyai.data.model.Report selectedReport = null;
    private final boolean isLoading = false;
    private final boolean isGenerating = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    @org.jetbrains.annotations.Nullable()
    private final com.bountyai.data.remote.ReportDto generatedReport = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String filterSeverity = null;
    
    public ReportsUiState(@org.jetbrains.annotations.NotNull()
    java.util.List<com.bountyai.data.model.Report> reports, @org.jetbrains.annotations.Nullable()
    com.bountyai.data.model.Report selectedReport, boolean isLoading, boolean isGenerating, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.Nullable()
    com.bountyai.data.remote.ReportDto generatedReport, @org.jetbrains.annotations.NotNull()
    java.lang.String filterSeverity) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.bountyai.data.model.Report> getReports() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.bountyai.data.model.Report getSelectedReport() {
        return null;
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    public final boolean isGenerating() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.bountyai.data.remote.ReportDto getGeneratedReport() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getFilterSeverity() {
        return null;
    }
    
    public ReportsUiState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.bountyai.data.model.Report> component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.bountyai.data.model.Report component2() {
        return null;
    }
    
    public final boolean component3() {
        return false;
    }
    
    public final boolean component4() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.bountyai.data.remote.ReportDto component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.bountyai.ui.screens.reports.ReportsUiState copy(@org.jetbrains.annotations.NotNull()
    java.util.List<com.bountyai.data.model.Report> reports, @org.jetbrains.annotations.Nullable()
    com.bountyai.data.model.Report selectedReport, boolean isLoading, boolean isGenerating, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.Nullable()
    com.bountyai.data.remote.ReportDto generatedReport, @org.jetbrains.annotations.NotNull()
    java.lang.String filterSeverity) {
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