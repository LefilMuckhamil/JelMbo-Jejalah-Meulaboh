package com.kelompok4.jelmbo_jelajahmeulaboh

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.kelompok4.jelmbo_jelajahmeulaboh.core.navigation.AppNavigation
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.theme.JelMboJelajahMeulabohTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val container = (application as JelMboApplication).container

        setContent {
            val scope = rememberCoroutineScope()
            val isDarkMode by container.themePreferences.isDarkMode.collectAsStateWithLifecycle(initialValue = false)

            JelMboJelajahMeulabohTheme(darkTheme = isDarkMode) {
                AppNavigation(
                    isDarkMode = isDarkMode,
                    onThemeToggle = {
                        scope.launch {
                            container.themePreferences.setDarkMode(!isDarkMode)
                        }
                    }
                )
            }
        }
    }
}
