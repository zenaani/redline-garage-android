package com.zenaani.redlinegarage

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.zenaani.redlinegarage.core.components.NavBar
import com.zenaani.redlinegarage.core.navigation.AppNavGraph
import com.zenaani.redlinegarage.core.navigation.Route
import com.zenaani.redlinegarage.core.navigation.TopLevelDestination
import com.zenaani.redlinegarage.core.navigation.isOnTopLevelDestination
import com.zenaani.redlinegarage.core.navigation.routeNameToTabIndex
import com.zenaani.redlinegarage.ui.theme.RedlineGarageTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RedlineGarageTheme {
                val navController = rememberNavController()

                // Derive the selected tab index directly from the current back-stack route so that
                // the NavBar always reflects truth — no separate selectedTab state needed.
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val selectedIndex = routeNameToTabIndex(
                    navBackStackEntry?.destination?.route
                )
                val showNavBar = navController.isOnTopLevelDestination()

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.background),
                ) {
                    AppNavGraph(navController = navController)

                    AnimatedVisibility(
                        visible = showNavBar,
                        modifier = Modifier.align(Alignment.BottomCenter),
                        enter = fadeIn() + slideInVertically { it },
                        exit = fadeOut() + slideOutVertically { it },
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    brush = Brush.verticalGradient(
                                        colors = listOf(
                                            Color.Transparent,
                                            Color.Black.copy(alpha = 0.85f),
                                            Color.Black,
                                        )
                                    )
                                )
                                .navigationBarsPadding()
                                .padding(top = 32.dp, bottom = 16.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            NavBar(
                                selectedIndex = selectedIndex,
                                onItemSelected = { index ->
                                    val destination = TopLevelDestination.entries
                                        .firstOrNull { it.navBarIndex == index }
                                        ?: return@NavBar
                                    val route = destination.route ?: return@NavBar

                                    navController.navigate(route) {
                                        // Pop up to Home so back-stack doesn't pile up
                                        popUpTo(Route.Home) { saveState = true }
                                        // Avoid multiple copies of the same destination
                                        launchSingleTop = true
                                        // Restore state when re-selecting a tab
                                        restoreState = true
                                    }
                                },
                            )
                        }
                    }
                }
            }
        }
    }
}