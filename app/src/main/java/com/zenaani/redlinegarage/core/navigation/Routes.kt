package com.zenaani.redlinegarage.core.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable
    object Splash : Route

    @Serializable
    object Home : Route

    @Serializable
    data class Model(val brandId: Int) : Route

    @Serializable
    data class Bike(val modelId: Int) : Route

    @Serializable
    data class Accessory(val accessoryId: Int) : Route

    @Serializable
    object Profile : Route

    @Serializable
    object Search : Route
}

/**
 * Maps each NavBar tab (by index) to a top-level [Route].
 * Only tabs with a non-null route are navigable; others are reserved for future screens.
 */
enum class TopLevelDestination(
    val navBarIndex: Int,
    val icon: ImageVector,
    val route: Route?,
) {
    HOME(navBarIndex = 0, icon = Icons.Default.Home, route = Route.Home),
    SEARCH(navBarIndex = 1, icon = Icons.Default.Search, route = Route.Search),
//    SAVED(navBarIndex = 2, icon = Icons.Default.Save, route = null),
    PROFILE(navBarIndex = 2, icon = Icons.Default.Person, route = Route.Profile),
}

/** Returns the [TopLevelDestination] whose route class name matches the current back-stack route. */
fun routeNameToTabIndex(routeClassName: String?): Int {
    return TopLevelDestination.entries.firstOrNull { dest ->
        dest.route?.let { it::class.qualifiedName == routeClassName } == true
    }?.navBarIndex ?: 0
}