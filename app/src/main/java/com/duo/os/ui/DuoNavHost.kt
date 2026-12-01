package com.duo.os.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.duo.os.core.AppContainer
import com.duo.os.ui.dashboard.DashboardScreen
import com.duo.os.ui.dashboard.DashboardViewModel
import com.duo.os.ui.onboarding.OnboardingScreen
import com.duo.os.ui.splash.SplashScreen

private object Routes {
    const val SPLASH = "splash"
    const val ONBOARDING = "onboarding"
    const val DASHBOARD = "dashboard"
}

@Composable
fun DuoNavHost(container: AppContainer) {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = Routes.SPLASH) {
        composable(Routes.SPLASH) {
            SplashScreen(onFinished = {
                val next = if (container.prefs.onboardingDone) Routes.DASHBOARD else Routes.ONBOARDING
                nav.navigate(next) { popUpTo(Routes.SPLASH) { inclusive = true } }
            })
        }
        composable(Routes.ONBOARDING) {
            OnboardingScreen(onDone = {
                container.prefs.onboardingDone = true
                nav.navigate(Routes.DASHBOARD) { popUpTo(Routes.ONBOARDING) { inclusive = true } }
            })
        }
        composable(Routes.DASHBOARD) {
            val vm: DashboardViewModel = viewModel(factory = DashboardViewModel.factory(container.core))
            DashboardScreen(vm)
        }
    }
}
