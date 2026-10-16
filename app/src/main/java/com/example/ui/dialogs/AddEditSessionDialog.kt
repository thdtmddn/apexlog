package com.example.ui.dialogs

import android.app.DatePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.SportsScore
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Gt7CarData
import com.example.data.Gt7CircuitData
import com.example.data.RacingSession
import com.example.ui.components.LapTimeInputSection
import com.example.ui.components.PillDragHandle
import com.example.ui.components.TcLevelBadge
import com.example.ui.components.TireCompoundBadge
import com.example.ui.components.getCompoundColor
import com.example.ui.theme.ApexRed
import com.example.ui.theme.DarkAsphalt
import com.example.ui.theme.DarkBorder
import com.example.ui.theme.DarkCardSurface
import com.example.ui.theme.DarkCardSurfaceElevated
import com.example.ui.theme.TelemetryCyan
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun AddEditSessionDialog(
    sessionToEdit: RacingSession?,
    onDismiss: () -> Unit,
    onSave: (
        circuitName: String,
        carModel: String,
        tireCategory: String,
        tireCompound: String,
        tcLevel: Int,
        bestLapTime: String,
        recordDate: String,
        notes: String,
        existingId: Long
    ) -> Unit
) {
    val context = LocalContext.current

    val todayStr = remember {
        SimpleDateFormat("yyyy.MM.dd", Locale.getDefault()).format(Date())
    }

    // Parse initial lap time into min, sec, ms
    val initialLap = sessionToEdit?.bestLapTime ?: ""
    val (parsedMin, parsedSec, parsedMs) = remember(initialLap) {
        if (initialLap.contains(":") && initialLap.contains(".")) {
            val parts = initialLap.split(":")
            val secMs = parts.getOrNull(1)?.split(".") ?: emptyList()
            Triple(parts[0], secMs.getOrNull(0) ?: "00", secMs.getOrNull(1) ?: "000")
        } else if (initialLap.contains(".")) {
            val parts = initialLap.split(".")
            Triple("1", parts[0], parts.getOrNull(1) ?: "000")
        } else {
            Triple("1", "58", "842")
        }
    }

    // Form states
    var recordDate by remember { mutableStateOf(sessionToEdit?.recordDate ?: todayStr) }
    var circuitName by remember { mutableStateOf(sessionToEdit?.circuitName ?: "Suzuka Circuit") }
    var carModel by remember { mutableStateOf(sessionToEdit?.carModel ?: "Porsche 911 GT3 RS (992)") }
    var tireCategory by remember { mutableStateOf(sessionToEdit?.tireCategory ?: "레이싱") }
    var tireCompound by remember { mutableStateOf(sessionToEdit?.tireCompound ?: "소프트") }
    var tcLevel by remember { mutableIntStateOf(sessionToEdit?.tcLevel ?: 2) }

    var minuteStr by remember { mutableStateOf(parsedMin) }
    var secondStr by remember { mutableStateOf(parsedSec) }
    var millisStr by remember { mutableStateOf(parsedMs) }

    var notes by remember { mutableStateOf(sessionToEdit?.notes ?: "") }

    var showCircuitPicker by remember { mutableStateOf(false) }
    var showCarPicker by remember { mutableStateOf(false) }

    val currentCircuit = remember(circuitName) {
        Gt7CircuitData.allCircuits.find { it.name.equals(circuitName, ignoreCase = true) }
    }
    val currentCarSpec = remember(carModel) {
        Gt7CarData.findCarSpec(carModel)
    }

    var circuitError by remember { mutableStateOf(false) }
    var carError by remember { mutableStateOf(false) }
    var dateError by remember { mutableStateOf(false) }

    val tireCategories = listOf("컴포트", "스포츠", "레이싱")
    val tireCompounds = listOf("소프트", "미디엄", "하드")

    // DatePicker
    val calendar = Calendar.getInstance()
    val datePickerDialog = remember {
        DatePickerDialog(
            context,
            { _, year, month, dayOfMonth ->
                val formatted = String.format(Locale.getDefault(), "%04d.%02d.%02d", year, month + 1, dayOfMonth)
                recordDate = formatted
                dateError = false
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            dismissOnBackPress = false,
            dismissOnClickOutside = false
        )
    ) {
        BackHandler {
            onDismiss()
        }

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.65f))
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { onDismiss() },
            contentAlignment = Alignment.BottomCenter
        ) {
            val maxDialogHeight = maxHeight * 0.90f
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp)
                    .heightIn(max = maxDialogHeight)
                    .navigationBarsPadding()
                    .imePadding()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { /* Absorb clicks inside sheet */ }
                    .testTag("add_edit_session_sheet"),
                shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
                color = DarkCardSurface,
                border = BorderStroke(1.dp, DarkBorder)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Pill handle at top: touch and pull down to dismiss
                    PillDragHandle(onDismiss = onDismiss)

                    // Header: '기록 추가' 또는 '기록 수정'
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(ApexRed.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (sessionToEdit == null) Icons.Default.Add else Icons.Default.Edit,
                            contentDescription = null,
                            tint = ApexRed
                        )
                    }
                    Text(
                        text = if (sessionToEdit == null) "기록 추가" else "기록 수정",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                IconButton(onClick = onDismiss) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "닫기",
                        tint = Color(0xFFA1ACB9)
                    )
                }
            }

            // 최상단: 기록 일자
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "기록 일자",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(DarkCardSurfaceElevated)
                            .border(0.8.dp, DarkBorder, RoundedCornerShape(6.dp))
                            .clickable {
                                recordDate = todayStr
                                dateError = false
                            }
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = "오늘 날짜로 입력",
                            color = TelemetryCyan,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                OutlinedTextField(
                    value = recordDate,
                    onValueChange = {
                        recordDate = it
                        if (it.isNotBlank()) dateError = false
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("record_date_input"),
                    placeholder = { Text("YYYY.MM.DD (예: 2026.10.16)", color = Color(0xFF6F7987)) },
                    isError = dateError,
                    supportingText = {
                        if (dateError) Text("기록 일자를 입력해주세요", color = Color(0xFFFF5252))
                    },
                    leadingIcon = {
                        Icon(Icons.Default.CalendarMonth, contentDescription = null, tint = TelemetryCyan)
                    },
                    trailingIcon = {
                        IconButton(onClick = { datePickerDialog.show() }) {
                            Icon(
                                imageVector = Icons.Default.CalendarMonth,
                                contentDescription = "달력에서 선택",
                                tint = TelemetryCyan
                            )
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = TelemetryCyan,
                        unfocusedBorderColor = DarkBorder,
                        focusedContainerColor = DarkAsphalt,
                        unfocusedContainerColor = DarkAsphalt
                    ),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true
                )
            }

            // 서킷: 리스트 선택 방식 (하단 작은 선택 바 제거)
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "서킷",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(DarkAsphalt)
                        .border(
                            width = 1.dp,
                            color = if (circuitError) Color(0xFFFF5252) else ApexRed.copy(alpha = 0.6f),
                            shape = RoundedCornerShape(10.dp)
                        )
                        .clickable { showCircuitPicker = true }
                        .padding(horizontal = 14.dp, vertical = 13.dp)
                        .testTag("circuit_select_button")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Default.Flag, contentDescription = null, tint = ApexRed)
                            Column {
                                Text(
                                    text = circuitName.ifBlank { "서킷을 선택해 주세요" },
                                    color = if (circuitName.isBlank()) Color(0xFF6F7987) else Color.White,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = currentCircuit?.let { "${it.country} · ${it.category}" } ?: "서킷 국가명 · 코스 종류",
                                    color = if (currentCircuit != null) ApexRed else Color(0xFF8692A3),
                                    fontSize = 12.sp,
                                    fontWeight = if (currentCircuit != null) FontWeight.Medium else FontWeight.Normal
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(ApexRed.copy(alpha = 0.2f))
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Text(
                                text = "서킷 변경",
                                color = ApexRed,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // 차량: 브랜드 -> 차종 선택 방식 (하단 작은 선택 바 제거)
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "차량",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(DarkAsphalt)
                        .border(
                            width = 1.dp,
                            color = if (carError) Color(0xFFFF5252) else TelemetryCyan.copy(alpha = 0.6f),
                            shape = RoundedCornerShape(10.dp)
                        )
                        .clickable { showCarPicker = true }
                        .padding(horizontal = 14.dp, vertical = 13.dp)
                        .testTag("car_select_button")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Default.DirectionsCar, contentDescription = null, tint = TelemetryCyan)
                            Column {
                                Text(
                                    text = carModel.ifBlank { "차량을 선택해 주세요" },
                                    color = if (carModel.isBlank()) Color(0xFF6F7987) else Color.White,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = currentCarSpec?.specSummary ?: "국가 · PS · Nm · 구동방식",
                                    color = if (currentCarSpec != null) TelemetryCyan else Color(0xFF8692A3),
                                    fontSize = 12.sp,
                                    fontWeight = if (currentCarSpec != null) FontWeight.Medium else FontWeight.Normal
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(TelemetryCyan.copy(alpha = 0.15f))
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Text(
                                text = "차량 선택",
                                color = TelemetryCyan,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // 타이어 종류 (좌/우 2개 섹터)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "타이어 종류",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    TireCompoundBadge(category = tireCategory, compound = tireCompound)
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // 왼쪽 섹터: [컴포트 / 스포츠 / 레이싱]
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(DarkAsphalt)
                            .border(1.dp, DarkBorder, RoundedCornerShape(10.dp))
                            .padding(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "카테고리 선택",
                            color = Color(0xFF8692A3),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(start = 2.dp, bottom = 2.dp)
                        )
                        tireCategories.forEach { category ->
                            val isSelected = tireCategory == category
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (isSelected) TelemetryCyan.copy(alpha = 0.2f) else DarkCardSurfaceElevated)
                                    .border(
                                        width = if (isSelected) 1.5.dp else 1.dp,
                                        color = if (isSelected) TelemetryCyan else DarkBorder,
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                    .clickable { tireCategory = category }
                                    .padding(vertical = 10.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = category,
                                    color = if (isSelected) Color.White else Color(0xFFC0CAD6),
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }

                    // 오른쪽 섹터: [소프트 / 미디엄 / 하드]
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(DarkAsphalt)
                            .border(1.dp, DarkBorder, RoundedCornerShape(10.dp))
                            .padding(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "컴파운드 선택",
                            color = Color(0xFF8692A3),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(start = 2.dp, bottom = 2.dp)
                        )
                        tireCompounds.forEach { compound ->
                            val isSelected = tireCompound == compound
                            val compoundColor = getCompoundColor(compound)
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (isSelected) compoundColor.copy(alpha = 0.25f) else DarkCardSurfaceElevated)
                                    .border(
                                        width = if (isSelected) 1.5.dp else 1.dp,
                                        color = if (isSelected) compoundColor else DarkBorder,
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                    .clickable { tireCompound = compound }
                                    .padding(vertical = 10.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = compound,
                                    color = if (isSelected) Color.White else Color(0xFFC0CAD6),
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                }
            }

            // TC Level: 초기 버전 (Stepper + Slider, 최대 5 유지)
            Card(
                colors = CardDefaults.cardColors(containerColor = DarkCardSurfaceElevated),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, DarkBorder)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "TC Level",
                                color = Color.White,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (tcLevel == 0) "OFF (어시스트 해제)" else "Level $tcLevel",
                                color = Color(0xFFA1ACB9),
                                fontSize = 12.sp
                            )
                        }
                        TcLevelBadge(tcLevel = tcLevel)
                    }

                    // Stepper + Slider (0 ~ 5)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        IconButton(
                            onClick = { if (tcLevel > 0) tcLevel-- },
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(DarkAsphalt)
                                .border(1.dp, DarkBorder, CircleShape)
                        ) {
                            Icon(Icons.Default.Remove, contentDescription = "TC 감소", tint = Color.White)
                        }

                        Slider(
                            value = tcLevel.toFloat(),
                            onValueChange = { tcLevel = it.toInt() },
                            valueRange = 0f..5f,
                            steps = 4,
                            modifier = Modifier.weight(1f),
                            colors = SliderDefaults.colors(
                                thumbColor = TelemetryCyan,
                                activeTrackColor = TelemetryCyan,
                                inactiveTrackColor = DarkBorder
                            )
                        )

                        IconButton(
                            onClick = { if (tcLevel < 5) tcLevel++ },
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(DarkAsphalt)
                                .border(1.dp, DarkBorder, CircleShape)
                        ) {
                            Icon(Icons.Default.Add, contentDescription = "TC 증가", tint = Color.White)
                        }
                    }
                }
            }

            // 최고 랩타임: 분, 초, 소수점초 3개 섹터 분할 입력
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "최고 랩타임",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                LapTimeInputSection(
                    minuteStr = minuteStr,
                    secondStr = secondStr,
                    millisStr = millisStr,
                    onMinuteChange = { minuteStr = it },
                    onSecondChange = { secondStr = it },
                    onMillisChange = { millisStr = it }
                )
            }

            // 세션 메모
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "세션 메모 (선택사항)",
                    color = Color(0xFFA1ACB9),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("예: 130R 전개 유지, 데그너 2 탈출 연석 주의", color = Color(0xFF6F7987)) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = TelemetryCyan,
                        unfocusedBorderColor = DarkBorder,
                        focusedContainerColor = DarkAsphalt,
                        unfocusedContainerColor = DarkAsphalt
                    ),
                    shape = RoundedCornerShape(10.dp),
                    minLines = 2,
                    maxLines = 3
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // 저장 버튼
            Button(
                onClick = {
                    var hasError = false
                    if (circuitName.isBlank()) {
                        circuitError = true
                        hasError = true
                    }
                    if (carModel.isBlank()) {
                        carError = true
                        hasError = true
                    }
                    if (recordDate.isBlank()) {
                        dateError = true
                        hasError = true
                    }
                    if (!hasError) {
                        val m = minuteStr.ifBlank { "0" }
                        val s = secondStr.padStart(2, '0').ifBlank { "00" }
                        val ms = millisStr.padStart(3, '0').ifBlank { "000" }
                        val combinedBestLap = "$m:$s.$ms"

                        onSave(
                            circuitName,
                            carModel,
                            tireCategory,
                            tireCompound,
                            tcLevel,
                            combinedBestLap,
                            recordDate,
                            notes,
                            sessionToEdit?.id ?: 0L
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("save_session_button"),
                colors = ButtonDefaults.buttonColors(containerColor = ApexRed),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.SportsScore,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Text(
                    text = if (sessionToEdit == null) "기록 저장하기" else "수정사항 저장하기",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
    }
}

    if (showCircuitPicker) {
        CircuitSelectDialog(
            selectedCircuitName = circuitName,
            onSelectCircuit = { selected ->
                circuitName = selected
                circuitError = false
            },
            onDismiss = { showCircuitPicker = false }
        )
    }

    if (showCarPicker) {
        CarSelectDialog(
            selectedCarName = carModel,
            onSelectCar = { selected ->
                carModel = selected
                carError = false
            },
            onDismiss = { showCarPicker = false }
        )
    }
}
