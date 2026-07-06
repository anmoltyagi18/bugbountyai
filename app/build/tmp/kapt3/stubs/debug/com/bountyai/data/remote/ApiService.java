package com.bountyai.data.remote;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\n\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u000fJ<\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0003\u0010\u0012\u001a\u00020\u00062\b\b\u0003\u0010\u0013\u001a\u00020\u00142\b\b\u0003\u0010\u0015\u001a\u00020\u00062\b\b\u0003\u0010\u0016\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u000fJ \u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001b0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00032\b\b\u0001\u0010\n\u001a\u00020\u001eH\u00a7@\u00a2\u0006\u0002\u0010\u001fJ6\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001b0\u00032\u0014\b\u0001\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001bH\u00a7@\u00a2\u0006\u0002\u0010\"\u00a8\u0006#"}, d2 = {"Lcom/bountyai/data/remote/ApiService;", "", "createPaymentOrder", "Lretrofit2/Response;", "Lcom/bountyai/data/remote/PaymentOrderResponse;", "plan", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateReport", "Lcom/bountyai/data/remote/ReportDto;", "request", "Lcom/bountyai/data/remote/ReportRequest;", "(Lcom/bountyai/data/remote/ReportRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProgramStats", "Lcom/bountyai/data/remote/ProgramStatsResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPrograms", "Lcom/bountyai/data/remote/ProgramsResponse;", "platform", "minBounty", "", "sortBy", "search", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getToolsStatus", "Lcom/bountyai/data/remote/ToolsStatusResponse;", "health", "", "startRecon", "Lcom/bountyai/data/remote/ReconResponse;", "Lcom/bountyai/data/remote/ReconRequest;", "(Lcom/bountyai/data/remote/ReconRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyPayment", "data", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface ApiService {
    
    @retrofit2.http.GET(value = "api/programs/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPrograms(@retrofit2.http.Query(value = "platform")
    @org.jetbrains.annotations.NotNull()
    java.lang.String platform, @retrofit2.http.Query(value = "min_bounty")
    double minBounty, @retrofit2.http.Query(value = "sort_by")
    @org.jetbrains.annotations.NotNull()
    java.lang.String sortBy, @retrofit2.http.Query(value = "search")
    @org.jetbrains.annotations.NotNull()
    java.lang.String search, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.bountyai.data.remote.ProgramsResponse>> $completion);
    
    @retrofit2.http.GET(value = "api/programs/stats")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getProgramStats(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.bountyai.data.remote.ProgramStatsResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/recon/start")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object startRecon(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.bountyai.data.remote.ReconRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.bountyai.data.remote.ReconResponse>> $completion);
    
    @retrofit2.http.GET(value = "api/recon/tools-status")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getToolsStatus(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.bountyai.data.remote.ToolsStatusResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/reports/generate")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object generateReport(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.bountyai.data.remote.ReportRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.bountyai.data.remote.ReportDto>> $completion);
    
    @retrofit2.http.POST(value = "api/payment/create-order")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createPaymentOrder(@retrofit2.http.Query(value = "plan")
    @org.jetbrains.annotations.NotNull()
    java.lang.String plan, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.bountyai.data.remote.PaymentOrderResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/payment/verify")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object verifyPayment(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> data, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.Map<java.lang.String, java.lang.String>>> $completion);
    
    @retrofit2.http.GET(value = "health")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object health(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.Map<java.lang.String, java.lang.String>>> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}