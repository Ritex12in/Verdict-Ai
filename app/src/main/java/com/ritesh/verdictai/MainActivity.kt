package com.ritesh.verdictai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ritesh.verdictai.ui.presentation.screen.character.CharactersScreen
import com.ritesh.verdictai.ui.presentation.screen.clue.CluesScreen
import com.ritesh.verdictai.ui.presentation.screen.log.DetectiveLogScreen
import com.ritesh.verdictai.ui.presentation.screen.main.MainScreen
import com.ritesh.verdictai.ui.presentation.screen.place.PlacesScreen
import com.ritesh.verdictai.ui.theme.VerdictAITheme
import dagger.hilt.EntryPoint
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VerdictAITheme {
                MainScreen()
            }
        }
    }
}