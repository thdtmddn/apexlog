package com.example.data

import kotlinx.coroutines.flow.Flow

class RacingRepository(private val dao: RacingSessionDao) {

    val allSessions: Flow<List<RacingSession>> = dao.getAllSessions()

    suspend fun getSessionById(id: Long): RacingSession? = dao.getSessionById(id)

    suspend fun insertSession(session: RacingSession): Long = dao.insertSession(session)

    suspend fun updateSession(session: RacingSession) = dao.updateSession(session)

    suspend fun deleteSessionById(id: Long) = dao.deleteSessionById(id)

    suspend fun seedSampleDataIfEmpty() {
        if (dao.getSessionCount() == 0) {
            val samples = listOf(
                RacingSession(
                    circuitName = "Suzuka Circuit",
                    carModel = "Porsche 911 GT3 RS (992)",
                    tireCategory = "레이싱",
                    tireCompound = "소프트",
                    tcLevel = 2,
                    bestLapTime = "1:58.842",
                    recordDate = "2026.10.16",
                    notes = "130R 전개 유지, 데그너 2 탈출 연석 주의"
                ),
                RacingSession(
                    circuitName = "Nürburgring Nordschleife",
                    carModel = "Nissan GT-R NISMO (R35)",
                    tireCategory = "스포츠",
                    tireCompound = "소프트",
                    tcLevel = 3,
                    bestLapTime = "6:58.319",
                    recordDate = "2026.10.15",
                    notes = "카루셀 안정 진입, 플루크플라츠 점프 후 착지 밸런스 점검"
                ),
                RacingSession(
                    circuitName = "Circuit de Spa-Francorchamps",
                    carModel = "Ferrari 296 GT3",
                    tireCategory = "레이싱",
                    tireCompound = "미디엄",
                    tcLevel = 1,
                    bestLapTime = "2:15.904",
                    recordDate = "2026.10.14",
                    notes = "오 루즈 전개 풀악셀 통과, 블랑시몽 안정적"
                ),
                RacingSession(
                    circuitName = "Trial Mountain Circuit",
                    carModel = "Toyota GR Supra RZ",
                    tireCategory = "스포츠",
                    tireCompound = "미디엄",
                    tcLevel = 2,
                    bestLapTime = "1:32.491",
                    recordDate = "2026.10.12",
                    notes = "마지막 시케인 연석 점프 최적화"
                )
            )
            dao.insertSessions(samples)
        }
    }
}
