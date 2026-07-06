package com.bountyai.ui.navigation;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\n\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u00a8\u0006\u001b"}, d2 = {"Lcom/bountyai/ui/navigation/Screen;", "", "route", "", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "AIAnalysis", "Home", "Pricing", "ProgramDetail", "Programs", "Recon", "ReconResult", "ReportDetail", "Reports", "Splash", "Lcom/bountyai/ui/navigation/Screen$AIAnalysis;", "Lcom/bountyai/ui/navigation/Screen$Home;", "Lcom/bountyai/ui/navigation/Screen$Pricing;", "Lcom/bountyai/ui/navigation/Screen$ProgramDetail;", "Lcom/bountyai/ui/navigation/Screen$Programs;", "Lcom/bountyai/ui/navigation/Screen$Recon;", "Lcom/bountyai/ui/navigation/Screen$ReconResult;", "Lcom/bountyai/ui/navigation/Screen$ReportDetail;", "Lcom/bountyai/ui/navigation/Screen$Reports;", "Lcom/bountyai/ui/navigation/Screen$Splash;", "app_debug"})
public abstract class Screen {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String route = null;
    
    private Screen(java.lang.String route) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getRoute() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/bountyai/ui/navigation/Screen$AIAnalysis;", "Lcom/bountyai/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class AIAnalysis extends com.bountyai.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.bountyai.ui.navigation.Screen.AIAnalysis INSTANCE = null;
        
        private AIAnalysis() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/bountyai/ui/navigation/Screen$Home;", "Lcom/bountyai/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Home extends com.bountyai.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.bountyai.ui.navigation.Screen.Home INSTANCE = null;
        
        private Home() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/bountyai/ui/navigation/Screen$Pricing;", "Lcom/bountyai/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Pricing extends com.bountyai.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.bountyai.ui.navigation.Screen.Pricing INSTANCE = null;
        
        private Pricing() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004\u00a8\u0006\u0007"}, d2 = {"Lcom/bountyai/ui/navigation/Screen$ProgramDetail;", "Lcom/bountyai/ui/navigation/Screen;", "()V", "createRoute", "", "handle", "name", "app_debug"})
    public static final class ProgramDetail extends com.bountyai.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.bountyai.ui.navigation.Screen.ProgramDetail INSTANCE = null;
        
        private ProgramDetail() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull()
        java.lang.String handle, @org.jetbrains.annotations.NotNull()
        java.lang.String name) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/bountyai/ui/navigation/Screen$Programs;", "Lcom/bountyai/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Programs extends com.bountyai.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.bountyai.ui.navigation.Screen.Programs INSTANCE = null;
        
        private Programs() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u00a8\u0006\u0007"}, d2 = {"Lcom/bountyai/ui/navigation/Screen$Recon;", "Lcom/bountyai/ui/navigation/Screen;", "()V", "createRoute", "", "domain", "program", "app_debug"})
    public static final class Recon extends com.bountyai.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.bountyai.ui.navigation.Screen.Recon INSTANCE = null;
        
        private Recon() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull()
        java.lang.String domain, @org.jetbrains.annotations.NotNull()
        java.lang.String program) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/bountyai/ui/navigation/Screen$ReconResult;", "Lcom/bountyai/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class ReconResult extends com.bountyai.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.bountyai.ui.navigation.Screen.ReconResult INSTANCE = null;
        
        private ReconResult() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/bountyai/ui/navigation/Screen$ReportDetail;", "Lcom/bountyai/ui/navigation/Screen;", "()V", "createRoute", "", "id", "", "app_debug"})
    public static final class ReportDetail extends com.bountyai.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.bountyai.ui.navigation.Screen.ReportDetail INSTANCE = null;
        
        private ReportDetail() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String createRoute(int id) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/bountyai/ui/navigation/Screen$Reports;", "Lcom/bountyai/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Reports extends com.bountyai.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.bountyai.ui.navigation.Screen.Reports INSTANCE = null;
        
        private Reports() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/bountyai/ui/navigation/Screen$Splash;", "Lcom/bountyai/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Splash extends com.bountyai.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.bountyai.ui.navigation.Screen.Splash INSTANCE = null;
        
        private Splash() {
        }
    }
}