package com.bountyai.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.*
import androidx.navigation.compose.*
import com.bountyai.ui.screens.home.HomeScreen
import com.bountyai.ui.screens.programs.ProgramsScreen
import com.bountyai.ui.screens.programs.ProgramDetailScreen
import com.bountyai.ui.screens.recon.ReconScreen
import com.bountyai.ui.screens.recon.ReconResultScreen
import com.bountyai.ui.screens.reports.ReportsScreen
import com.bountyai.ui.screens.reports.ReportDetailScreen
import com.bountyai.ui.screens.ai.AIAnalysisScreen
import com.bountyai.ui.screens.pricing.PricingScreen
import com.bountyai.ui.screens.splash.SplashScreen

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
    object Programs : Screen("programs")
    object ProgramDetail : Screen("program_detail/{handle}/{name}") {
        fun createRoute(handle: String, name: String) =
            "program_detail/$handle/${name.replace("/", "_")}"
    }

    object Recon : Screen("recon?domain={domain}&program={program}") {
        fun createRoute(domain: String = "", program: String = "") =
            "recon?domain=$domain&program=$program"
    }

    object ReconResult : Screen("recon_result")
    object Reports : Screen("reports")
    object ReportDetail : Screen("report_detail/{id}") {
        fun createRoute(id: Int) = "report_detail/$id"
    }

    object AIAnalysis : Screen("ai_analysis")
    object Pricing : Screen("pricing")
}

@Composable
fun BountyNavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        modifier = modifier
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onReady = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(navController)
        }

        composable(Screen.Programs.route) {
            ProgramsScreen(navController)
        }

        composable(
            Screen.ProgramDetail.route,
            arguments = listOf(
                navArgument("handle") { type = NavType.StringType },
                navArgument("name") { type = NavType.StringType }
            )
        ) { entry ->
            ProgramDetailScreen(
                navController = navController,
                handle = entry.arguments?.getString("handle") ?: "",
                name = entry.arguments?.getString("name") ?: ""
            )
        }

        composable(
            Screen.Recon.route,
            arguments = listOf(
                navArgument("domain") {
                    type = NavType.StringType
                    defaultValue = ""
                },
                navArgument("program") {
                    type = NavType.StringType
                    defaultValue = ""
                }
            )
        ) { entry ->
            ReconScreen(
                navController = navController,
                initialDomain = entry.arguments?.getString("domain") ?: "",
                initialProgram = entry.arguments?.getString("program") ?: ""
            )
        }

        composable(Screen.ReconResult.route) {
            ReconResultScreen(navController)
        }

        composable(Screen.Reports.route) {
            ReportsScreen(navController)
        }

        composable(
            Screen.ReportDetail.route,
            arguments = listOf(
                navArgument("id") { type = NavType.IntType }
            )
        ) { entry ->
            ReportDetailScreen(
                navController = navController,
                reportId = entry.arguments?.getInt("id") ?: 0
            )
        }

        composable(Screen.AIAnalysis.route) {
            AIAnalysisScreen(navController)
        }

        composable(Screen.Pricing.route) {
            PricingScreen(navController)
        }
    }
}
