package com.zenaani.redlinegarage.core.components.performance

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zenaani.redlinegarage.ui.theme.BodoniModa
import com.zenaani.redlinegarage.ui.theme.Inter
import com.zenaani.redlinegarage.ui.theme.Red

/** Design tokens for the performance dashboard, aligned with Redline Garage UI. */
object PerfColors {
    val Background = Color.Black
    val Card = Color(0xFF0A0A0A)
    val CardBorder = Color.White.copy(alpha = 0.12f)
    val Divider = Color.White.copy(alpha = 0.12f)
    val Grid = Color.White.copy(alpha = 0.08f)

    val TextPrimary = Color.White
    val TextSecondary = Color.Gray
    val TextLabel = Color.White

    val GaugeTrack = Color.White.copy(alpha = 0.12f)
    val GaugeActive = Red

    val Power = Red
    val Torque = Color.White
}

object PerfType {
    val ValueFont: FontFamily = BodoniModa
    val BodyFont: FontFamily = Inter

    /** Matches KEY FIGURES section header typography on BikeScreen. */
    val SectionLabel = TextStyle(
        color = Color.White,
        fontSize = 10.sp,
        fontWeight = FontWeight.ExtraLight,
        letterSpacing = 3.sp,
    )
    val StatLabel = TextStyle(
        color = Color.Gray,
        fontSize = 10.sp,
        fontWeight = FontWeight.ExtraLight,
        letterSpacing = 2.sp,
    )

    /** Larger title used when the card header carries an icon. */
    val CardTitleLarge = SectionLabel.copy(fontSize = 14.sp)

    val RowLabel = TextStyle(
        color = Color.Gray,
        fontFamily = BodyFont,
        fontSize = 11.sp,
        fontWeight = FontWeight.ExtraLight,
    )
    val RowValue = TextStyle(
        color = Color.White,
        fontFamily = ValueFont,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
    )
    val RowUnit = TextStyle(
        color = Color.White,
        fontFamily = ValueFont,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
    )

    val GaugeValue = TextStyle(
        color = Color.White,
        fontFamily = ValueFont,
        fontSize = 34.sp,
        fontWeight = FontWeight.Bold,
    )
    val GaugeUnit = TextStyle(
        color = Color.White,
        fontFamily = ValueFont,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
    )

    val StatValue = TextStyle(
        color = Color.White,
        fontFamily = ValueFont,
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
    )
    val StatUnit = TextStyle(
        color = Color.White,
        fontFamily = ValueFont,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
    )

    val Caption = TextStyle(
        color = Color.Gray,
        fontFamily = BodyFont,
        fontSize = 11.sp,
        fontWeight = FontWeight.ExtraLight,
    )
    val Legend = TextStyle(
        color = Color.Gray,
        fontFamily = BodyFont,
        fontSize = 11.sp,
        fontWeight = FontWeight.ExtraLight,
    )
    val AxisLabel = TextStyle(
        color = Color.Gray,
        fontFamily = BodyFont,
        fontSize = 10.sp,
        fontWeight = FontWeight.ExtraLight,
    )
}

/**
 * Dark bordered card with KEY FIGURES header styling.
 * Pass [icon] (e.g. [IconBadge]) to show a leading icon in the header.
 */
@Composable
fun PerformanceCard(
    title: String,
    modifier: Modifier = Modifier,
    icon: (@Composable () -> Unit)? = null,
    titleStyle: TextStyle = PerfType.SectionLabel,
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        color = PerfColors.Card,
        border = BorderStroke(1.dp, PerfColors.CardBorder),
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (icon != null) {
                    icon()
                    Spacer(Modifier.width(12.dp))
                }
                Text(text = title.uppercase(), style = titleStyle)
            }
            Spacer(Modifier.height(12.dp))
            content()
        }
    }
}