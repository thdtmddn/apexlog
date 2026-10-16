package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.ApexRed
import com.example.ui.theme.DarkBorder
import com.example.ui.theme.DarkCardSurfaceElevated
import com.example.ui.theme.TelemetryAmber

fun getCompoundColor(compound: String): Color {
    return when (compound.trim()) {
        "소프트", "Soft" -> ApexRed
        "미디엄", "Medium" -> TelemetryAmber
        "하드", "Hard" -> Color(0xFFE2E8F0)
        else -> Color(0xFFB0BEC5)
    }
}

fun getTireCode(category: String, compound: String): String {
    val catChar = when (category.trim()) {
        "레이싱", "Racing" -> "R"
        "스포츠", "Sports" -> "S"
        "컴포트", "Comfort" -> "C"
        else -> "R"
    }
    val compChar = when (compound.trim()) {
        "소프트", "Soft" -> "S"
        "미디엄", "Medium" -> "M"
        "하드", "Hard" -> "H"
        else -> "M"
    }
    return "$catChar$compChar"
}

@Composable
fun TireCompoundBadge(
    category: String,
    compound: String,
    modifier: Modifier = Modifier
) {
    val compoundColor = getCompoundColor(compound)
    val tireCode = getTireCode(category, compound)
    val isHard = compoundColor == Color(0xFFE2E8F0)

    // Harmonized split telemetry badge with matched 28.dp height
    Row(
        modifier = modifier
            .height(28.dp)
            .clip(RoundedCornerShape(6.dp))
            .border(1.dp, compoundColor.copy(alpha = 0.5f), RoundedCornerShape(6.dp)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Left Box: Tire Code (RS, SS, etc.)
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .background(compoundColor)
                .padding(horizontal = 7.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = tireCode,
                color = if (isHard) Color.Black else Color.White,
                fontFamily = FontFamily.Monospace,
                fontSize = 11.sp,
                fontWeight = FontWeight.Black
            )
        }

        // Right Box: Category + Compound
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .background(compoundColor.copy(alpha = 0.15f))
                .padding(horizontal = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "$category: $compound",
                color = if (isHard) Color.White else compoundColor,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun TireStatusCard(
    category: String,
    compound: String,
    modifier: Modifier = Modifier
) {
    val compoundColor = getCompoundColor(compound)
    val tireCode = getTireCode(category, compound)
    val isHard = compoundColor == Color(0xFFE2E8F0)

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(DarkCardSurfaceElevated)
            .border(1.dp, DarkBorder, RoundedCornerShape(12.dp))
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "타이어 종류 (TIRE TYPE)",
            color = Color(0xFF8C98A9),
            fontSize = 11.sp,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.SemiBold
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Sized and harmonized tire code emblem
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(compoundColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = tireCode,
                    color = if (isHard) Color.Black else Color.White,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Black
                )
            }

            Text(
                text = "$category / $compound",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
