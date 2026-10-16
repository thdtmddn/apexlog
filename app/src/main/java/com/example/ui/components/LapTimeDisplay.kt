package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.ApexRed
import com.example.ui.theme.ApexRedBright
import com.example.ui.theme.DarkAsphalt

fun formatLapTimeToTwoDigitMin(lapTime: String): String {
    if (lapTime.isBlank()) return "--:--.---"
    val parts = lapTime.split(":")
    if (parts.size == 2) {
        val min = parts[0].padStart(2, '0')
        val secMs = parts[1]
        return "$min:$secMs"
    }
    return lapTime
}

@Composable
fun LapTimeBadge(
    lapTime: String,
    modifier: Modifier = Modifier,
    isLarge: Boolean = false
) {
    val formattedLap = formatLapTimeToTwoDigitMin(lapTime)

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color(0xFF2A0D10),
                        Color(0xFF1E0A0C)
                    )
                )
            )
            .border(
                width = 1.dp,
                color = ApexRed.copy(alpha = 0.6f),
                shape = RoundedCornerShape(8.dp)
            )
            .padding(horizontal = if (isLarge) 16.dp else 10.dp, vertical = if (isLarge) 10.dp else 6.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Timer,
                contentDescription = "Lap Time",
                tint = ApexRedBright,
                modifier = Modifier.padding(end = 2.dp)
            )
            Text(
                text = formattedLap,
                color = Color.White,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize = if (isLarge) 24.sp else 16.sp,
                letterSpacing = 1.sp
            )
        }
    }
}

@Composable
fun HeroLapTimeDisplay(
    lapTime: String,
    modifier: Modifier = Modifier
) {
    val formattedLap = formatLapTimeToTwoDigitMin(lapTime)

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF221114),
                        DarkAsphalt
                    )
                )
            )
            .border(
                width = 1.5.dp,
                brush = Brush.horizontalGradient(
                    listOf(ApexRed, Color(0xFF5A1A22), ApexRed)
                ),
                shape = RoundedCornerShape(16.dp)
            )
            .padding(20.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(ApexRed)
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "BEST LAP",
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        fontFamily = FontFamily.Monospace
                    )
                }
                Text(
                    text = "BEST RECORD",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Medium
                )
            }

            Text(
                text = formattedLap,
                color = Color.White,
                fontSize = 36.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.5.sp
            )
        }
    }
}
