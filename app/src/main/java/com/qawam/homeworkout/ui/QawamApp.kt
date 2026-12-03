package com.qawam.homeworkout.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.FitnessCenter
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import com.qawam.homeworkout.ui.screens.DisclaimerScreen
import com.qawam.homeworkout.ui.screens.ExerciseDetailScreen
import com.qawam.homeworkout.ui.screens.HomeScreen
import com.qawam.homeworkout.ui.screens.LibraryScreen
import com.qawam.homeworkout.ui.screens.OnboardingScreen
import com.qawam.homeworkout.ui.screens.ProgramScreen
import com.qawam.homeworkout.ui.screens.ProgressScreen
import com.qawam.homeworkout.ui.screens.SettingsScreen
import com.qawam.homeworkout.ui.screens.WorkoutPlayerScreen
import com.qawam.homeworkout.ui.theme.NatureBackdrop
import com.qawam.homeworkout.ui.theme.QawamTheme

private enum class MainTab(val labelAr: String, val icon: ImageVector) {
    HOME("الرئيسية", Icons.Rounded.Home),
    PROGRAM("البرنامج", Icons.Rounded.CalendarMonth),
    LIBRARY("التمارين", Icons.Rounded.FitnessCenter),
    PROGRESS("تقدمي", Icons.Rounded.Insights),
    SETTINGS("الإعدادات", Icons.Rounded.Settings)
}

@Composable
fun QawamApp(
    viewModel: QawamViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val activeSession by viewModel.activeSession.collectAsState()

    var currentTab by remember { mutableStateOf(MainTab.HOME) }
    var selectedExerciseId by remember { mutableStateOf<String?>(null) }
    var editingProgram by remember { mutableStateOf(false) }

    QawamTheme(
        themeMode = state.profile.themeMode,
        fontScaleOption = state.profile.fontScale
    ) {
        NatureBackdrop {
            when {
                !state.isLoaded -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }

                !state.profile.disclaimerAccepted -> {
                    DisclaimerScreen(onAccept = viewModel::acceptDisclaimer)
                }

                !state.profile.onboardingCompleted || editingProgram -> {
                    OnboardingScreen(
                        initialProfile = state.profile,
                        onComplete = { level, goal, days, mins, lowImpact ->
                            viewModel.saveOnboarding(level, goal, days, mins, lowImpact)
                            editingProgram = false
                        }
                    )
                }

                activeSession != null -> {
                    val session = activeSession!!
                    WorkoutPlayerScreen(
                        dayPlan = session,
                        soundEnabledInitial = state.profile.soundEnabled,
                        hapticsEnabled = state.profile.hapticsEnabled,
                        onComplete = { durationMin, completedCount, feedback ->
                            viewModel.completeSession(session, durationMin, completedCount, feedback)
                            viewModel.clearActiveSession()
                            currentTab = MainTab.PROGRESS
                        },
                        onExit = viewModel::clearActiveSession
                    )
                }

                selectedExerciseId != null -> {
                    ExerciseDetailScreen(
                        exerciseId = selectedExerciseId!!,
                        onBack = { selectedExerciseId = null }
                    )
                }

                else -> {
                    Scaffold(
                        containerColor = Color.Transparent,
                        bottomBar = {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.90f)
                            ) {
                                MainTab.entries.forEach { tab ->
                                    NavigationBarItem(
                                        selected = currentTab == tab,
                                        onClick = { currentTab = tab },
                                        icon = { Icon(tab.icon, contentDescription = tab.labelAr) },
                                        label = { Text(tab.labelAr, maxLines = 1) }
                                    )
                                }
                            }
                        }
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .statusBarsPadding()
                                .padding(innerPadding)
                        ) {
                            when (currentTab) {
                                MainTab.HOME -> HomeScreen(
                                    state = state,
                                    onStartWorkout = viewModel::startSession,
                                    onOpenProgram = { currentTab = MainTab.PROGRAM },
                                    onOpenExercise = { selectedExerciseId = it }
                                )

                                MainTab.PROGRAM -> ProgramScreen(
                                    state = state,
                                    onStartWorkout = viewModel::startSession
                                )

                                MainTab.LIBRARY -> LibraryScreen(
                                    onSelectExercise = { selectedExerciseId = it }
                                )

                                MainTab.PROGRESS -> ProgressScreen(
                                    state = state,
                                    onAddMeasurement = viewModel::addMeasurement,
                                    onDeleteMeasurement = viewModel::deleteMeasurement
                                )

                                MainTab.SETTINGS -> SettingsScreen(
                                    profile = state.profile,
                                    onUpdateTheme = viewModel::updateThemeMode,
                                    onUpdateFontScale = viewModel::updateFontScale,
                                    onUpdateSoundHaptics = viewModel::updateSoundHaptics,
                                    onUpdateReminder = viewModel::updateReminder,
                                    onEditProgram = { editingProgram = true }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
