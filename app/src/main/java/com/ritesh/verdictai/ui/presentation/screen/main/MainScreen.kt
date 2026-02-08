package com.ritesh.verdictai.ui.presentation.screen.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.ritesh.verdictai.ui.presentation.screen.character.CharactersScreen
import com.ritesh.verdictai.ui.presentation.screen.clue.CluesScreen
import com.ritesh.verdictai.ui.presentation.screen.log.DetectiveLogScreen
import com.ritesh.verdictai.ui.presentation.screen.place.PlacesScreen

@Composable
fun MainScreen() {
    var selectedScreen by remember { mutableStateOf(MainScreenList.LOGSCREEN) }

    Scaffold(
        bottomBar = {BottomNavigation(
            selectedScreen = selectedScreen
        ) {selectedScreen = it }}
    ) {paddingValues ->
        val modifier = Modifier.padding(paddingValues)
        when(selectedScreen){
            MainScreenList.LOGSCREEN -> DetectiveLogScreen(modifier)
            MainScreenList.PLACESCREEN -> PlacesScreen(modifier)
            MainScreenList.CLUESCREEN -> CluesScreen(modifier)
            MainScreenList.CHARACTERSCREEN -> CharactersScreen(modifier)
        }
    }
}