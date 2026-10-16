package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.RacingDatabase
import com.example.data.RacingRepository
import com.example.ui.RacingUiState
import com.example.ui.Screen
import com.example.ui.SimRacingViewModel
import com.example.ui.dialogs.AddEditSessionDialog
import com.example.ui.screens.MainLogScreen
import com.example.ui.screens.SessionDetailScreen
import com.example.ui.theme.ApexLogTheme
import androidx.activity.SystemBarStyle
import com.example.ui.theme.DarkAsphalt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )

        val database = RacingDatabase.getDatabase(this)
        val repository = RacingRepository(database.racingSessionDao())

        setContent {
            ApexLogTheme {
                val viewModel: SimRacingViewModel = viewModel(
                    factory = SimRacingViewModel.provideFactory(repository)
                )
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding(),
                    color = DarkAsphalt
                ) {
                    SimRacingApp(
                        uiState = uiState,
                        onSearchQueryChanged = viewModel::updateSearchQuery,
                        onSessionClick = viewModel::openDetail,
                        onAddClick = viewModel::openAddDialog,
                        onBack = { viewModel.navigateBack() },
                        onEdit = viewModel::openEditDialog,
                        onDelete = viewModel::deleteSession,
                        onDismissDialog = viewModel::closeDialog,
                        onSaveSession = viewModel::saveSession
                    )
                }
            }
        }
    }
}

@Composable
fun SimRacingApp(
    uiState: RacingUiState,
    onSearchQueryChanged: (String) -> Unit,
    onSessionClick: (com.example.data.RacingSession) -> Unit,
    onAddClick: () -> Unit,
    onBack: () -> Unit,
    onEdit: (com.example.data.RacingSession) -> Unit,
    onDelete: (Long) -> Unit,
    onDismissDialog: () -> Unit,
    onSaveSession: (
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
    AnimatedContent(
        targetState = uiState.currentScreen,
        transitionSpec = {
            if (targetState is Screen.Detail) {
                (slideInHorizontally { width -> width } + fadeIn()).togetherWith(
                    slideOutHorizontally { width -> -width } + fadeOut()
                )
            } else {
                (slideInHorizontally { width -> -width } + fadeIn()).togetherWith(
                    slideOutHorizontally { width -> width } + fadeOut()
                )
            }
        },
        label = "ScreenTransition"
    ) { screen ->
        when (screen) {
            is Screen.Main -> {
                MainLogScreen(
                    sessions = uiState.filteredSessions,
                    searchQuery = uiState.searchQuery,
                    onSearchQueryChanged = onSearchQueryChanged,
                    onSessionClick = onSessionClick,
                    onAddClick = onAddClick
                )
            }
            is Screen.Detail -> {
                val session = uiState.selectedSession
                if (session != null) {
                    SessionDetailScreen(
                        session = session,
                        onBack = onBack,
                        onEdit = onEdit,
                        onDelete = onDelete
                    )
                } else {
                    MainLogScreen(
                        sessions = uiState.filteredSessions,
                        searchQuery = uiState.searchQuery,
                        onSearchQueryChanged = onSearchQueryChanged,
                        onSessionClick = onSessionClick,
                        onAddClick = onAddClick
                    )
                }
            }
        }
    }

    if (uiState.showAddEditDialog) {
        AddEditSessionDialog(
            sessionToEdit = uiState.editingSession,
            onDismiss = onDismissDialog,
            onSave = onSaveSession
        )
    }
}
