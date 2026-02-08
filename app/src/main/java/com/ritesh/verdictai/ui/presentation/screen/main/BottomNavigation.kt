package com.ritesh.verdictai.ui.presentation.screen.main

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun BottomNavigation(
    selectedScreen: MainScreenList,
    onClick:(MainScreenList)-> Unit
) {
    NavigationBar {
        MainScreenList.entries.forEach { screen->
            NavigationBarItem(
                selected = selectedScreen == screen,
                onClick = {onClick(screen)},
                icon = {
                    Icon(
                        imageVector = screen.icon,
                        contentDescription = screen.screenName
                    )
                },
                label = { Text(screen.screenName) }
            )
        }
    }
}