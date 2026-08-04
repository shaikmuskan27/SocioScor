package com.socioscor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.socioscor.core.theme.SocioScorTheme
import com.socioscor.feature.consent.ConsentScreen
import com.socioscor.feature.dashboard.DashboardScreen
import com.socioscor.feature.inspector.InspectorScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SocioScorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    NavHost(navController = navController, startDestination = "dashboard") {
                        composable("dashboard") {
                            DashboardScreen(
                                onNavigateToSettings = { navController.navigate("consent") },
                                onNavigateToInspector = { navController.navigate("inspector") }
                            )
                        }
                        composable("consent") {
                            ConsentScreen(
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }
                        composable("inspector") {
                            InspectorScreen(
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
