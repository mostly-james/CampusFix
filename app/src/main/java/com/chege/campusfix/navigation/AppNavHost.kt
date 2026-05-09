package com.chege.campusfix.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.chege.campusfix.ui.screens.SplashScreen
import com.chege.campusfix.ui.screens.auth.LoginScreen
import com.chege.campusfix.ui.screens.auth.RegisterScreen
import com.chege.campusfix.ui.screens.home.HomeScreen
import com.chege.campusfix.ui.screens.issues.IssueDetailsScreen
import com.chege.campusfix.ui.screens.issues.ReportIssueScreen
import com.chege.campusfix.ui.screens.issues.ViewIssuesScreen
import com.chege.campusfix.ui.screens.profile.ProfileScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ROUTE_SPLASH
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(navController)
        }

        composable(ROUTE_LOGIN) {
            LoginScreen(navController)
        }

        composable(ROUTE_REGISTER) {
            RegisterScreen(navController)
        }

        composable(ROUTE_HOME) {
            HomeScreen(navController)
        }

        composable(ROUTE_REPORT) {
            ReportIssueScreen(navController)
        }

        composable(ROUTE_VIEW_ISSUES) {
            ViewIssuesScreen(navController)
        }

        composable(ROUTE_PROFILE) {
            ProfileScreen(navController)
        }

        composable(ROUTE_ISSUE_DETAILS) {
            IssueDetailsScreen(navController)
        }
    }
}