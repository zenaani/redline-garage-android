package com.zenaani.redlinegarage.core.navigation

import com.zenaani.redlinegarage.ui.profile.ProfileScreen
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.zenaani.redlinegarage.ui.accessory.AccessoryScreen
import com.zenaani.redlinegarage.ui.bike.BikeScreen
import com.zenaani.redlinegarage.ui.home.HomeScreen
import com.zenaani.redlinegarage.ui.models.ModelsScreen
import com.zenaani.redlinegarage.ui.search.SearchScreen
import com.zenaani.redlinegarage.ui.splash.SplashScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
) {
    NavHost(
        navController = navController,
        startDestination = Route.Splash,
    ) {
        composable<Route.Splash> {
            SplashScreen(
                onSplashFinished = {
                    navController.navigate(Route.Home) {
                        popUpTo<Route.Splash> { inclusive = true }
                    }
                }
            )
        }

        composable<Route.Home> {
            HomeScreen(
                onItemClick = { navController.navigate(Route.Bike(modelId = it)) },
                onExploreBannerClick = { navController.navigate(Route.Bike(1)) },
            )
        }

        composable<Route.Model> {
            ModelsScreen(
                onItemClick = { modelId ->
                    navController.navigate(Route.Bike(modelId))
                }
            )
        }

        composable<Route.Bike> {
            BikeScreen(onAccessoryClick = { navController.navigate(Route.Accessory(accessoryId = it)) })
        }

        composable<Route.Accessory> {
            AccessoryScreen()
        }

        composable<Route.Search> {
            SearchScreen(
                onItemClick = { modelId ->
                    navController.navigate(Route.Bike(modelId = modelId))
                }
            )
        }

        composable<Route.Profile> {
            ProfileScreen()
        }
    }
}

/** Routes where the NavBar should be visible. */
private val topLevelRoutes = setOf(
    Route.Home::class.qualifiedName,
    Route.Search::class.qualifiedName,
    Route.Profile::class.qualifiedName,
)

/** Returns true when the current destination is a top-level tab screen. */
@Composable
fun NavHostController.isOnTopLevelDestination(): Boolean {
    val navBackStackEntry by currentBackStackEntryAsState()
    return navBackStackEntry?.destination?.route?.let { fullRoute ->
        topLevelRoutes.any { it != null && fullRoute.startsWith(it) }
    } ?: false
}