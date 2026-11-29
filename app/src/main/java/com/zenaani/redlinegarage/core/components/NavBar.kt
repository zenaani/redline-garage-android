package com.zenaani.redlinegarage.core.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.zenaani.redlinegarage.core.navigation.TopLevelDestination

// Proportions matched to reference capsule (~3.53:1 width-to-height, concentric circle indicator)
//private val NavBarWidth = 268.dp
private val NavBarWidth = 200.dp
private val NavBarHeight = 76.dp
private val NavBarBorderWidth = 2.dp
private val NavBarContentInset = 10.dp // 2.dp border + 8.dp gap = 38.dp outer radius - 28.dp indicator radius
private val IndicatorSize = NavBarHeight - (NavBarContentInset * 2) // 56.dp
private val IconSize = 24.dp

private val NavBarBackground = Color(0xFF0A0A0A)
private val NavBarBorder = Color(0xFF1A1A1A)
private val IndicatorBackground = Color(0xFF1A1A1A)
private val SelectedTint = Color.White
private val UnselectedTint = Color(0xFF949494)

private val navDestinations = TopLevelDestination.entries.sortedBy { it.navBarIndex }

@Composable
fun NavBar(
    modifier: Modifier = Modifier,
    selectedIndex: Int = 0,
    onItemSelected: (Int) -> Unit = {},
) {
    val safeIndex = selectedIndex.coerceIn(0, navDestinations.lastIndex)
    // -1f = left slot, 1f = right slot. Combined with IndicatorSize slots and SpaceBetween
    // arrangement inside the inset container, the sliding circle aligns over each slot center.
    val bias by animateFloatAsState(
        targetValue = if (navDestinations.size <= 1) 0f else -1f + 2f * safeIndex / (navDestinations.size - 1),
        animationSpec = tween(600),
        label = "navPillBias",
    )

    Box(
        modifier = modifier
            .size(width = NavBarWidth, height = NavBarHeight)
            .clip(CircleShape)
            .background(color = NavBarBackground, shape = CircleShape)
            .border(width = NavBarBorderWidth, color = NavBarBorder, shape = CircleShape)
            .padding(NavBarContentInset),
    ) {
        // Sliding circular active indicator
        Box(
            modifier = Modifier
                .size(IndicatorSize)
                .align(BiasAlignment(horizontalBias = bias, verticalBias = 0f))
                .background(color = IndicatorBackground, shape = CircleShape),
        )

        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            navDestinations.forEachIndexed { index, destination ->
                val tint by animateColorAsState(
                    targetValue = if (index == safeIndex) SelectedTint else UnselectedTint,
                    animationSpec = tween(durationMillis = 250),
                    label = "navIconTint$index",
                )

                Box(
                    modifier = Modifier
                        .size(IndicatorSize)
                        .clip(CircleShape)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            role = Role.Tab,
                        ) { onItemSelected(index) },
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = destination.icon,
                        contentDescription = destination.name.lowercase().replaceFirstChar { it.uppercase() },
                        modifier = Modifier.size(IconSize),
                        tint = tint,
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
fun NavBarPreview() {
    var selected by remember { mutableIntStateOf(0) }
    Box(
        modifier = Modifier
            .background(Color.Black)
            .padding(24.dp),
    ) {
        NavBar(
            selectedIndex = selected,
            onItemSelected = { selected = it },
        )
    }
}