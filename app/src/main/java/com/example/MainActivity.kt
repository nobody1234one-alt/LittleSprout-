package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.PreferencesRepository
import com.example.data.local.CareTrackerRepository
import com.example.data.local.LittleSproutDatabase
import com.example.ui.LittleSproutApp
import com.example.ui.LittleSproutViewModel
import com.example.ui.theme.LittleSproutTheme

class MainActivity : ComponentActivity() {

    private val viewModel: LittleSproutViewModel by viewModels {
        val db = LittleSproutDatabase.getInstance(applicationContext)
        LittleSproutViewModel.Factory(
            prefsRepository = PreferencesRepository(applicationContext),
            trackerRepository = CareTrackerRepository(db),
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val state by viewModel.uiState.collectAsStateWithLifecycle()
            val systemDark = isSystemInDarkTheme()
            val darkTheme = state.useDarkThemeOverride ?: systemDark

            LittleSproutTheme(darkTheme = darkTheme) {
                LittleSproutApp(
                    viewModel = viewModel,
                    isDarkTheme = darkTheme,
                )
            }
        }
    }
}
