package com.zenaani.redlinegarage.core.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.zenaani.redlinegarage.ui.theme.BodoniModa

@Composable
fun RedlineLogo(
    modifier: Modifier = Modifier,
    titleSize: TextUnit = 24.sp,
    subtitleSize: TextUnit = 10.sp,
    subtitleLetterSpacing: TextUnit = 3.sp,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    titleRevealProgress: (() -> Float)? = null,
    revealColor: Color = Color.Red,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = horizontalAlignment,
    ) {
        if (titleRevealProgress == null) {
            Text(
                text = "REDLINE",
                fontSize = titleSize,
                lineHeight = titleSize,
                color = Color.White,
                fontFamily = BodoniModa,
                fontWeight = FontWeight.Bold,
            )
        } else {
            Box {
                Text(
                    text = "REDLINE",
                    fontSize = titleSize,
                    lineHeight = titleSize,
                    color = Color.White,
                    fontFamily = BodoniModa,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = "REDLINE",
                    fontSize = titleSize,
                    lineHeight = titleSize,
                    color = revealColor,
                    fontFamily = BodoniModa,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.drawWithContent {
                        val fraction = titleRevealProgress().coerceIn(0f, 1f)
                        if (fraction > 0f) {
                            clipRect(right = size.width * fraction) {
                                this@drawWithContent.drawContent()
                            }
                        }
                    },
                )
            }
        }
        Text(
            text = "GARAGE",
            fontSize = subtitleSize,
            color = Color.White,
            fontWeight = FontWeight.ExtraLight,
            letterSpacing = subtitleLetterSpacing,
        )
    }
}
