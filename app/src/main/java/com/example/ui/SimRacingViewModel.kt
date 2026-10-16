package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.RacingRepository
import com.example.data.RacingSession
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface Screen {
    data object Main : Screen
    data class Detail(val sessionId: Long) : Screen
}

data class RacingUiState(
    val sessions: List<RacingSession> = emptyList(),
    val filteredSessions: List<RacingSession> = emptyList(),
    val searchQuery: String = "",
    val currentScreen: Screen = Screen.Main,
    val selectedSession: RacingSession? = null,
    val showAddEditDialog: Boolean = false,
    val editingSession: RacingSession? = null,
    val isLoading: Boolean = false
)

class SimRacingViewModel(private val repository: RacingRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(RacingUiState(isLoading = true))
    val uiState: StateFlow<RacingUiState> = _uiState.asStateFlow()

    private var allSessionsCache: List<RacingSession> = emptyList()

    init {
        viewModelScope.launch {
            repository.seedSampleDataIfEmpty()
        }
        viewModelScope.launch {
            repository.allSessions.collect { sessions ->
                allSessionsCache = sessions
                applyFilter()
            }
        }
    }

    private fun applyFilter() {
        val current = _uiState.value

        // Sort by recordDate descending, then by timestamp descending
        val sorted = allSessionsCache.sortedWith(
            compareByDescending<RacingSession> { it.recordDate }
                .thenByDescending { it.timestamp }
        )

        val filtered = sorted.filter { session ->
            if (current.searchQuery.isBlank()) true
            else {
                session.circuitName.contains(current.searchQuery, ignoreCase = true) ||
                        session.carModel.contains(current.searchQuery, ignoreCase = true) ||
                        session.recordDate.contains(current.searchQuery, ignoreCase = true) ||
                        session.notes.contains(current.searchQuery, ignoreCase = true)
            }
        }

        val updatedSelected = if (current.currentScreen is Screen.Detail) {
            sorted.find { it.id == current.currentScreen.sessionId }
        } else current.selectedSession

        _uiState.value = current.copy(
            sessions = sorted,
            filteredSessions = filtered,
            selectedSession = updatedSelected,
            isLoading = false
        )
    }

    fun updateSearchQuery(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
        applyFilter()
    }

    fun openDetail(session: RacingSession) {
        _uiState.value = _uiState.value.copy(
            selectedSession = session,
            currentScreen = Screen.Detail(session.id)
        )
    }

    fun navigateBack(): Boolean {
        if (_uiState.value.currentScreen is Screen.Detail) {
            _uiState.value = _uiState.value.copy(
                currentScreen = Screen.Main,
                selectedSession = null
            )
            return true
        }
        return false
    }

    fun openAddDialog() {
        _uiState.value = _uiState.value.copy(
            editingSession = null,
            showAddEditDialog = true
        )
    }

    fun openEditDialog(session: RacingSession) {
        _uiState.value = _uiState.value.copy(
            editingSession = session,
            showAddEditDialog = true
        )
    }

    fun closeDialog() {
        _uiState.value = _uiState.value.copy(
            showAddEditDialog = false,
            editingSession = null
        )
    }

    fun saveSession(
        circuitName: String,
        carModel: String,
        tireCategory: String,
        tireCompound: String,
        tcLevel: Int,
        bestLapTime: String,
        recordDate: String,
        notes: String,
        existingId: Long = 0
    ) {
        viewModelScope.launch {
            val session = RacingSession(
                id = existingId,
                circuitName = circuitName.trim(),
                carModel = carModel.trim(),
                tireCategory = tireCategory.trim(),
                tireCompound = tireCompound.trim(),
                tcLevel = tcLevel.coerceIn(0, 5),
                bestLapTime = bestLapTime.trim(),
                recordDate = recordDate.trim(),
                notes = notes.trim(),
                timestamp = if (existingId != 0L) {
                    _uiState.value.editingSession?.timestamp ?: System.currentTimeMillis()
                } else System.currentTimeMillis()
            )

            if (existingId == 0L) {
                repository.insertSession(session)
            } else {
                repository.updateSession(session)
            }
            closeDialog()
        }
    }

    fun deleteSession(sessionId: Long) {
        viewModelScope.launch {
            repository.deleteSessionById(sessionId)
            if (_uiState.value.currentScreen is Screen.Detail &&
                (_uiState.value.currentScreen as Screen.Detail).sessionId == sessionId
            ) {
                navigateBack()
            }
        }
    }

    companion object {
        fun provideFactory(repository: RacingRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return SimRacingViewModel(repository) as T
                }
            }
    }
}
