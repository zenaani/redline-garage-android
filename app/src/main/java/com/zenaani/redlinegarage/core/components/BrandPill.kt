package com.zenaani.redlinegarage.core.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage

private val SelectedPillColor = Color(0xFFCC0000)
private val UnselectedPillColor = Color.DarkGray.copy(0.3f)

@Composable
fun BrandPill(
    modifier: Modifier = Modifier,
    name: String = "HONDA",
    logo: String,
    isSelected: Boolean = false,
    onClick: () -> Unit,
) {
    val backgroundColor by animateColorAsState(
        targetValue = if (isSelected) SelectedPillColor else UnselectedPillColor,
        animationSpec = tween(durationMillis = 650),
        label = "brandPillBackground",
    )

    Box(
        modifier = modifier
            .size(64.dp)
            .clip(CircleShape)
            .background(backgroundColor)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        AsyncImage(
            model = logo,
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape),
            contentDescription = name,
        )
    }
}

@Preview
@Composable
fun BrandPillPreview() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        BrandPill(logo = "", isSelected = false, onClick = { })
        BrandPill(logo = "", isSelected = true, onClick = { })
    }
}