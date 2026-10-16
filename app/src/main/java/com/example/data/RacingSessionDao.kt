package com.example.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface RacingSessionDao {

    @Query("SELECT * FROM racing_sessions ORDER BY recordDate DESC, timestamp DESC")
    fun getAllSessions(): Flow<List<RacingSession>>

    @Query("SELECT * FROM racing_sessions WHERE id = :id LIMIT 1")
    suspend fun getSessionById(id: Long): RacingSession?

    @Query("SELECT COUNT(*) FROM racing_sessions")
    suspend fun getSessionCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSession(session: RacingSession): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSessions(sessions: List<RacingSession>)

    @Update
    suspend fun updateSession(session: RacingSession)

    @Delete
    suspend fun deleteSession(session: RacingSession)

    @Query("DELETE FROM racing_sessions WHERE id = :id")
    suspend fun deleteSessionById(id: Long)

    @Query("DELETE FROM racing_sessions")
    suspend fun clearAll()
}
