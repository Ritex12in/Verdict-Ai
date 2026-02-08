package com.ritesh.verdictai.ui.presentation.screen.main

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilePresent
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector

enum class MainScreenList(val screenName: String, val icon: ImageVector) {
    LOGSCREEN("Logs", Icons.Default.FilePresent),
    CLUESCREEN("Clues", Icons.Default.Search),
    CHARACTERSCREEN("Characters", Icons.Default.Person),
    PLACESCREEN("Places", Icons.Default.Place)
}