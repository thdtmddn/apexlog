package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "racing_sessions")
data class RacingSession(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val circuitName: String,     // 1. 서킷
    val carModel: String,        // 2. 차량
    val tireCategory: String,    // 컴포트, 스포츠, 레이싱
    val tireCompound: String,    // 소프트, 미디엄, 하드
    val tcLevel: Int,            // 4. TC Level (0 = OFF, 1 ~ 5)
    val bestLapTime: String,     // 최고 랩타임
    val recordDate: String,      // 사용자 지정 기록 일자 (예: 2026.10.16)
    val notes: String = "",      // 메모
    val timestamp: Long = System.currentTimeMillis()
)
