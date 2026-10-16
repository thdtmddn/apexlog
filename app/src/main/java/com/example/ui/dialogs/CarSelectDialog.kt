package com.example.ui.dialogs

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.Gt7Brand
import com.example.data.Gt7CarData
import com.example.data.Gt7CarSpec
import com.example.ui.theme.ApexRed
import com.example.ui.theme.DarkAsphalt
import com.example.ui.theme.DarkBorder
import com.example.ui.theme.DarkCardSurface
import com.example.ui.theme.DarkCardSurfaceElevated
import com.example.ui.theme.TelemetryCyan

@Composable
fun CarSelectDialog(
    selectedCarName: String,
    onSelectCar: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var selectedBrand by remember { mutableStateOf<Gt7Brand?>(null) }
    var searchQuery by remember { mutableStateOf("") }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            dismissOnBackPress = false,
            dismissOnClickOutside = false
        )
    ) {
        // Intercept back button: return to brand list if brand is selected, or clear search, or dismiss
        BackHandler {
            if (searchQuery.isNotBlank()) {
                searchQuery = ""
            } else if (selectedBrand != null) {
                selectedBrand = null
            } else {
                onDismiss()
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.65f))
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) {
                    if (selectedBrand != null) {
                        selectedBrand = null
                    } else {
                        onDismiss()
                    }
                },
            contentAlignment = Alignment.BottomCenter
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp)
                    .navigationBarsPadding()
                    .imePadding()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { /* Absorb clicks inside sheet */ }
                    .testTag("car_select_sheet"),
                shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
                color = DarkCardSurface,
                border = BorderStroke(1.dp, DarkBorder)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 680.dp)
                        .padding(horizontal = 20.dp, vertical = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (selectedBrand != null && searchQuery.isBlank()) {
                        IconButton(
                            onClick = { selectedBrand = null },
                            modifier = Modifier.size(34.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "브랜드 목록으로",
                                tint = Color.White
                            )
                        }
                    } else {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(TelemetryCyan.copy(alpha = 0.15f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.DirectionsCar,
                                contentDescription = null,
                                tint = TelemetryCyan,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Column {
                        Text(
                            text = if (searchQuery.isNotBlank()) "차량 검색 결과"
                            else selectedBrand?.name ?: "제조사 선택",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (searchQuery.isNotBlank()) "전체 차종 검색"
                            else if (selectedBrand != null) "${selectedBrand?.country} • ${selectedBrand?.cars?.size ?: 0}개 수록 차종"
                            else "총 ${Gt7CarData.allBrands.size}개 자동차 브랜드",
                            color = TelemetryCyan,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }

                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, contentDescription = "닫기", tint = Color(0xFFA1ACB9))
                }
            }

            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("car_search_input"),
                placeholder = { Text("브랜드명, 모델명 검색 (예: 911, M4, NSX)...", color = Color(0xFF6F7987), fontSize = 13.sp) },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null, tint = Color(0xFF9AA4B2))
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Default.Close, contentDescription = "지우기", tint = Color(0xFF8692A3))
                        }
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

            // Content List
            if (searchQuery.isNotBlank()) {
                // Search across all models
                val searchResults = remember(searchQuery) {
                    Gt7CarData.allBrands.flatMap { brand ->
                        brand.cars.filter {
                            it.name.contains(searchQuery, ignoreCase = true) ||
                            it.country.contains(searchQuery, ignoreCase = true) ||
                            it.powerType.contains(searchQuery, ignoreCase = true) ||
                            brand.name.contains(searchQuery, ignoreCase = true) ||
                            brand.koreanName.contains(searchQuery, ignoreCase = true)
                        }.map { car -> brand to car }
                    }
                }

                LazyColumn(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (searchResults.isEmpty()) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(30.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "'$searchQuery' 일치 차종이 없습니다",
                                    color = Color(0xFF8C98A9),
                                    fontSize = 14.sp
                                )
                            }
                        }
                    } else {
                        items(searchResults) { (brand, car) ->
                            val isSelected = car.name == selectedCarName
                            CarItemRow(
                                car = car,
                                brandName = brand.name,
                                isSelected = isSelected,
                                onClick = {
                                    onSelectCar(car.name)
                                    onDismiss()
                                }
                            )
                        }
                    }
                }
            } else if (selectedBrand == null) {
                // Step 1: Brands list
                LazyColumn(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(Gt7CarData.allBrands, key = { it.id }) { brand ->
                        BrandItemRow(
                            brand = brand,
                            onClick = { selectedBrand = brand }
                        )
                    }
                }
            } else {
                // Step 2: Selected Brand's Cars list
                val brandCars = selectedBrand?.cars ?: emptyList()
                LazyColumn(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(brandCars) { car ->
                        val isSelected = car.name == selectedCarName
                        CarItemRow(
                            car = car,
                            brandName = selectedBrand?.name ?: "",
                            isSelected = isSelected,
                            onClick = {
                                onSelectCar(car.name)
                                onDismiss()
                            }
                        )
                    }
                }
            }
        }
    }
    }
}
}

@Composable
fun BrandItemRow(
    brand: Gt7Brand,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(DarkAsphalt)
            .border(1.dp, DarkBorder, RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 12.dp)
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
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(DarkCardSurfaceElevated),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.DirectionsCar,
                        contentDescription = null,
                        tint = TelemetryCyan,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = brand.name,
                        color = Color.White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${brand.country} • ${brand.cars.size}개 차종 수록",
                        color = Color(0xFF8692A3),
                        fontSize = 11.sp
                    )
                }
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = Color(0xFF8692A3),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun CarItemRow(
    car: Gt7CarSpec,
    brandName: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(if (isSelected) TelemetryCyan.copy(alpha = 0.15f) else DarkAsphalt)
            .border(
                width = if (isSelected) 1.5.dp else 1.dp,
                color = if (isSelected) TelemetryCyan else DarkBorder,
                shape = RoundedCornerShape(10.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 11.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = car.name,
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = car.specSummary,
                    color = TelemetryCyan,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            if (isSelected) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "선택됨",
                    tint = TelemetryCyan,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
