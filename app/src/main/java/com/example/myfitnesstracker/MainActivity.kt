package com.example.myfitnesstracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myfitnesstracker.ui.screen.ActivityScreen
import com.example.myfitnesstracker.ui.screen.AllActivitiesScreen
import com.example.myfitnesstracker.ui.screen.DashboardScreen
import com.example.myfitnesstracker.ui.screen.LoginScreen
import com.example.myfitnesstracker.ui.screen.ProfileScreen
import com.example.myfitnesstracker.ui.screen.RegisterScreen
import com.example.myfitnesstracker.ui.screen.SetGoalScreen
import com.example.myfitnesstracker.ui.screen.ViewGoalsScreen
import com.example.myfitnesstracker.ui.theme.MyFitnessTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sessionManager = SessionManager(this)
        val apiHelper = APIHelper(this)

        setContent {
            MyFitnessTrackerTheme {
                val navController = rememberNavController()
                val startDestination = if (sessionManager.isLoggedIn()) "dashboard" else "login"

                NavHost(
                    navController = navController,
                    startDestination = startDestination
                ) {
                    composable("register") {
                        RegisterScreen(
                            navController = navController,
                            apiHelper = apiHelper
                        )
                    }
                    composable("login") {
                        LoginScreen(
                            navController = navController,
                            apiHelper = apiHelper,
                            sessionManager = sessionManager
                        )
                    }
                    composable("dashboard") {
                        DashboardScreen(
                            sessionManager = sessionManager,
                            navController = navController
                        )
                    }
                    composable("setgoal") {
                        SetGoalScreen(
                            navController = navController,
                            apiHelper = apiHelper,
                            sessionManager = sessionManager
                        )
                    }
                    composable("viewgoals") {
                        ViewGoalsScreen(
                            navController = navController,
                            apiHelper = apiHelper,
                            sessionManager = sessionManager
                        )
                    }
                    composable("profile") {
                        ProfileScreen(
                            navController = navController,
                            apiHelper = apiHelper,
                            sessionManager = sessionManager
                        )
                    }
                    composable("activity") {
                        ActivityScreen(
                            navController = navController,
                            apiHelper = apiHelper,
                            sessionManager = sessionManager
                        )
                    }
                    composable("allactivities") {
                        AllActivitiesScreen(
                            navController = navController,
                            apiHelper = apiHelper,
                            sessionManager = sessionManager
                        )
                    }
                }
            }
        }
    }
}