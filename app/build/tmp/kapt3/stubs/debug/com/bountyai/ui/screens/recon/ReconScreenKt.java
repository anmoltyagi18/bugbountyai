package com.bountyai.ui.screens.recon;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0003\u001a\u0018\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0003\u001a.\u0010\t\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007\u001a\u0010\u0010\r\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003\u001a\u0018\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003\u00a8\u0006\u0012"}, d2 = {"ReconInputForm", "", "state", "Lcom/bountyai/ui/screens/recon/ReconUiState;", "viewModel", "Lcom/bountyai/ui/screens/recon/ReconViewModel;", "ReconResultView", "navController", "Landroidx/navigation/NavController;", "ReconScreen", "initialDomain", "", "initialProgram", "ScanningView", "ToolStatus", "name", "isAvailable", "", "app_debug"})
public final class ReconScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void ReconScreen(@org.jetbrains.annotations.NotNull()
    androidx.navigation.NavController navController, @org.jetbrains.annotations.NotNull()
    java.lang.String initialDomain, @org.jetbrains.annotations.NotNull()
    java.lang.String initialProgram, @org.jetbrains.annotations.NotNull()
    com.bountyai.ui.screens.recon.ReconViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ReconInputForm(com.bountyai.ui.screens.recon.ReconUiState state, com.bountyai.ui.screens.recon.ReconViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ToolStatus(java.lang.String name, boolean isAvailable) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ScanningView(com.bountyai.ui.screens.recon.ReconUiState state) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ReconResultView(com.bountyai.ui.screens.recon.ReconUiState state, androidx.navigation.NavController navController) {
    }
}