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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.ApexRed
import com.example.ui.theme.ApexRedBright
import com.example.ui.theme.DarkAsphalt
import com.example.ui.theme.DarkBorder
import com.example.ui.theme.DarkCardSurfaceElevated
import com.example.ui.theme.TelemetryCyan

@Composable
fun LapTimeInputSection(
    minuteStr: String,
    secondStr: String,
    millisStr: String,
    onMinuteChange: (String) -> Unit,
    onSecondChange: (String) -> Unit,
    onMillisChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(DarkAsphalt)
            .border(1.dp, DarkBorder, RoundedCornerShape(12.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Preview Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Timer,
                    contentDescription = null,
                    tint = ApexRedBright,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = "랩타임 미리보기",
                    color = Color(0xFF8C98A9),
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.SemiBold
                )
            }

            // Formatted preview badge
            val formatted = "${minuteStr.ifBlank { "0" }}:${secondStr.padStart(2, '0').ifBlank { "00" }}.${millisStr.padStart(3, '0').ifBlank { "000" }}"
            Text(
                text = formatted,
                color = Color.White,
                fontSize = 18.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.sp
            )
        }

        // 3-Sector Input Row: [ 분 ] : [ 초 ] . [ 소수점(밀리초) ]
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Sector 1: 분 (Min)
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "분 (MIN)",
                    color = Color(0xFFA1ACB9),
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold
                )
                OutlinedTextField(
                    value = minuteStr,
                    onValueChange = { input ->
                        val digits = input.filter { it.isDigit() }.take(2)
                        onMinuteChange(digits)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("lap_min_input"),
                    placeholder = { Text("0", textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth(), color = Color(0xFF6F7987)) },
                    textStyle = TextStyle(
                        color = Color.White,
                        fontSize = 18.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = ApexRed,
                        unfocusedBorderColor = DarkBorder,
                        focusedContainerColor = DarkCardSurfaceElevated,
                        unfocusedContainerColor = DarkCardSurfaceElevated
                    ),
                    shape = RoundedCornerShape(8.dp),
                    singleLine = true
                )
            }

            Text(
                text = ":",
                color = ApexRed,
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                fontFamily = FontFamily.Monospace,
                modifier = Modifier.padding(top = 16.dp)
            )

            // Sector 2: 초 (Sec)
            Column(
                modifier = Modifier.weight(1.1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "초 (SEC)",
                    color = Color(0xFFA1ACB9),
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold
                )
                OutlinedTextField(
                    value = secondStr,
                    onValueChange = { input ->
                        val digits = input.filter { it.isDigit() }.take(2)
                        val num = digits.toIntOrNull() ?: 0
                        if (num < 60) {
                            onSecondChange(digits)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("lap_sec_input"),
                    placeholder = { Text("00", textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth(), color = Color(0xFF6F7987)) },
                    textStyle = TextStyle(
                        color = Color.White,
                        fontSize = 18.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = ApexRed,
                        unfocusedBorderColor = DarkBorder,
                        focusedContainerColor = DarkCardSurfaceElevated,
                        unfocusedContainerColor = DarkCardSurfaceElevated
                    ),
                    shape = RoundedCornerShape(8.dp),
                    singleLine = true
                )
            }

            Text(
                text = ".",
                color = TelemetryCyan,
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                fontFamily = FontFamily.Monospace,
                modifier = Modifier.padding(top = 16.dp)
            )

            // Sector 3: 소수점초 (Millis)
            Column(
                modifier = Modifier.weight(1.3f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "소수점 (MS)",
                    color = Color(0xFFA1ACB9),
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold
                )
                OutlinedTextField(
                    value = millisStr,
                    onValueChange = { input ->
                        val digits = input.filter { it.isDigit() }.take(3)
                        onMillisChange(digits)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("lap_ms_input"),
                    placeholder = { Text("000", textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth(), color = Color(0xFF6F7987)) },
                    textStyle = TextStyle(
                        color = Color.White,
                        fontSize = 18.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = TelemetryCyan,
                        unfocusedBorderColor = DarkBorder,
                        focusedContainerColor = DarkCardSurfaceElevated,
                        unfocusedContainerColor = DarkCardSurfaceElevated
                    ),
                    shape = RoundedCornerShape(8.dp),
                    singleLine = true
                )
            }
        }

        // Quick Minute Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            listOf("1분", "2분", "6분", "7분", "8분").forEach { label ->
                val minVal = label.replace("분", "")
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(6.dp))
                        .background(if (minuteStr == minVal) ApexRed.copy(alpha = 0.25f) else DarkCardSurfaceElevated)
                        .border(
                            0.8.dp,
                            if (minuteStr == minVal) ApexRed else DarkBorder,
                            RoundedCornerShape(6.dp)
                        )
                        .clickable { onMinuteChange(minVal) }
                        .padding(vertical = 4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        color = if (minuteStr == minVal) Color.White else Color(0xFF9AA4B2),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}
