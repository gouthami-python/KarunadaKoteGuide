package com.hrms.karunadakoteguide

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.hrms.karunadakoteguide.presentation.screens.HomeScreen
import com.hrms.karunadakoteguide.presentation.screens.SplashScreen
import com.hrms.karunadakoteguide.navigation.AppNavigation
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import com.hrms.karunadakoteguide.ui.theme.KarunadaKoteGuideTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            var showSplash by remember {
                mutableStateOf(true)
            }

            if (showSplash) {

                SplashScreen(
                    onEnter = {
                        showSplash = false
                    }
                )

            } else {

                AppNavigation()
            }
        }
        }
    }