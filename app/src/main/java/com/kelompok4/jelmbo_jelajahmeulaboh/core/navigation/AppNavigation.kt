package com.kelompok4.jelmbo_jelajahmeulaboh.core.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.AppViewModelProvider
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.components.AppBottomBar
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.components.BottomNavItem
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.detail.DetailScreen
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.explore.ExploreScreen
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.favorite.FavoriteScreen
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.home.HomeScreen
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.plan.PlanScreen
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.settings.SettingsScreen
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.splash.SplashScreen

@Composable
fun AppNavigation(
    isDarkMode: Boolean,
    onThemeToggle: () -> Unit,
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomBarRoutes = listOf(
        BottomNavItem.Home.route,
        BottomNavItem.Explore.route,
        BottomNavItem.Favorite.route,
        BottomNavItem.Plan.route,
        BottomNavItem.Settings.route
    )

    val showBottomBar = currentRoute in bottomBarRoutes

    Scaffold(
        bottomBar = {
            AnimatedVisibility(
                visible = showBottomBar,
                enter = fadeIn(animationSpec = tween(300, easing = FastOutSlowInEasing)),
                exit = fadeOut(animationSpec = tween(300, easing = FastOutSlowInEasing))
            ) {
                AppBottomBar(
                    currentRoute = currentRoute,
                    onNavigateToRoute = { route ->
                        navController.navigate(route) {
                            popUpTo(BottomNavItem.Home.route) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "splash",
            modifier = Modifier.padding(innerPadding),
            enterTransition = { fadeIn(animationSpec = tween(180, easing = FastOutSlowInEasing)) },
            exitTransition = { fadeOut(animationSpec = tween(180, easing = FastOutSlowInEasing)) },
            popEnterTransition = { fadeIn(animationSpec = tween(180, easing = FastOutSlowInEasing)) },
            popExitTransition = { fadeOut(animationSpec = tween(180, easing = FastOutSlowInEasing)) }
        ) {
            composable(
                route = "splash",
                exitTransition = { fadeOut(animationSpec = tween(300, easing = FastOutSlowInEasing)) }
            ) {
                SplashScreen(
                    onSplashFinished = {
                        navController.navigate(BottomNavItem.Home.route) {
                            popUpTo("splash") {
                                inclusive = true
                            }
                        }
                    }
                )
            }

            composable(
                route = BottomNavItem.Home.route,
                enterTransition = { fadeIn(animationSpec = tween(300, easing = FastOutSlowInEasing)) }
            ) {
                HomeScreen(
                    viewModel = viewModel(factory = AppViewModelProvider.Factory),
                    isDarkMode = isDarkMode,
                    onThemeToggle = onThemeToggle,
                    onNavigateToDetail = { destinationId ->
                        navController.navigate("detail/$destinationId")
                    },
                    onNavigateToExplore = {
                        navController.navigate(BottomNavItem.Explore.route) {
                            popUpTo(BottomNavItem.Home.route) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }

            composable(BottomNavItem.Explore.route) {
                ExploreScreen(
                    viewModel = viewModel(factory = AppViewModelProvider.Factory),
                    onNavigateToDetail = { destinationId ->
                        navController.navigate("detail/$destinationId")
                    }
                )
            }

            composable(BottomNavItem.Favorite.route) {
                FavoriteScreen(
                    viewModel = viewModel(factory = AppViewModelProvider.Factory),
                    onNavigateToDetail = { destinationId ->
                        navController.navigate("detail/$destinationId")
                    }
                )
            }

            composable(BottomNavItem.Plan.route) {
                PlanScreen(
                    viewModel = viewModel(factory = AppViewModelProvider.Factory),
                    onNavigateToDetail = { destinationId ->
                        navController.navigate("detail/$destinationId")
                    }
                )
            }

            composable(BottomNavItem.Settings.route) {
                SettingsScreen(
                    viewModel = viewModel(factory = AppViewModelProvider.Factory)
                )
            }

            composable(
                route = "detail/{destinationId}",
                arguments = listOf(navArgument("destinationId") { type = NavType.StringType })
            ) { backStackEntry ->
                val destinationId = backStackEntry.arguments?.getString("destinationId") ?: ""
                DetailScreen(
                    destinationId = destinationId,
                    viewModel = viewModel(factory = AppViewModelProvider.Factory),
                    onBackClick = { navController.navigateUp() }
                )
            }
        }
    }
}
