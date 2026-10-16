package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.ApexRed
import com.example.ui.theme.DarkAsphalt
import com.example.ui.theme.DarkBorder
import com.example.ui.theme.DarkCardSurfaceElevated
import com.example.ui.theme.TelemetryAmber
import com.example.ui.theme.TelemetryCyan

@Composable
fun InteractiveTcGauge(
    tcLevel: Int,
    onLevelChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val statusText = if (tcLevel == 0) "OFF (해제)" else "Level $tcLevel / 5"
    val statusColor = when {
        tcLevel == 0 -> Color(0xFF8C98A9)
        tcLevel in 1..2 -> TelemetryCyan
        tcLevel in 3..4 -> TelemetryAmber
        else -> ApexRed
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(DarkAsphalt)
            .border(1.dp, DarkBorder, RoundedCornerShape(12.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Status Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "TC Level 게이지",
                color = Color(0xFF8C98A9),
                fontSize = 11.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = statusText,
                color = statusColor,
                fontSize = 13.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold
            )
        }

        // Interactive Segmented Gauge Bar with - / + buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Decrement Button
            IconButton(
                onClick = { if (tcLevel > 0) onLevelChange(tcLevel - 1) },
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(DarkCardSurfaceElevated)
                    .border(1.dp, DarkBorder, CircleShape)
                    .testTag("tc_decrement_btn")
            ) {
                Icon(
                    imageVector = Icons.Default.Remove,
                    contentDescription = "TC 감소",
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
            }

            // OFF Button
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .background(if (tcLevel == 0) Color(0xFF384050) else DarkCardSurfaceElevated)
                    .border(1.dp, if (tcLevel == 0) Color(0xFF8C98A9) else DarkBorder, RoundedCornerShape(6.dp))
                    .clickable { onLevelChange(0) }
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "OFF",
                    color = if (tcLevel == 0) Color.White else Color(0xFF78849E),
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold
                )
            }

            // 5 Segmented Gauge Bars (Tapping any segment sets level directly!)
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                for (step in 1..5) {
                    val isActive = step <= tcLevel
                    val activeColor = when {
                        step in 1..2 -> TelemetryCyan
                        step in 3..4 -> TelemetryAmber
                        else -> ApexRed
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(32.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(if (isActive) activeColor else Color(0xFF1E232B))
                            .border(
                                width = 1.dp,
                                color = if (isActive) activeColor else Color(0xFF2C3440),
                                shape = RoundedCornerShape(4.dp)
                            )
                            .clickable { onLevelChange(step) },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "$step",
                            color = if (isActive) (if (step in 1..2) Color.Black else Color.White) else Color(0xFF5A6677),
                            fontSize = 12.sp,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Black
                        )
                    }
                }
            }

            // Increment Button
            IconButton(
                onClick = { if (tcLevel < 5) onLevelChange(tcLevel + 1) },
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(DarkCardSurfaceElevated)
                    .border(1.dp, DarkBorder, CircleShape)
                    .testTag("tc_increment_btn")
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "TC 증가",
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}
