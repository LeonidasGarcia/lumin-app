package com.luminteam.lumin.ui.navigation

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.luminteam.lumin.ui.screens.learn.chat.AiChatScreen
import com.luminteam.lumin.ui.theme.LuminBackground
import com.luminteam.lumin.ui.viewmodels.AIChatViewModel
import com.luminteam.lumin.ui.viewmodels.ContentViewModel
import com.luminteam.lumin.ui.viewmodels.LevelNavigationViewModel
import com.luminteam.lumin.ui.viewmodels.SettingsViewModel
import com.luminteam.lumin.ui.viewmodels.UserViewModel

@Suppress("UNUSED_PARAMETER")
@Composable
fun MainNavigation(
    initialToken: String?,
    userViewModel: UserViewModel,
    settingsViewModel: SettingsViewModel,
    contentViewModel: ContentViewModel,
    levelNavigationViewModel: LevelNavigationViewModel,
    aiChatViewModel: AIChatViewModel,
    modifier: Modifier = Modifier
) {
    val systemUiController = rememberSystemUiController()

    SideEffect {
        systemUiController.setStatusBarColor(
            color = LuminBackground
        )
    }

    Log.d("MainNavigation", "Cargando solo el modulo del tutor IA")

    AiChatScreen(
        aiChatViewModel = aiChatViewModel,
        levelName = "Basico",
        sectionName = "Variables",
        username = "Invitado",
        age = 20,
    )
}
