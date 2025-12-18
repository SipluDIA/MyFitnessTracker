package com.example.myfitnesstracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sessionManager = SessionManager(this)
        val apiHelper = APIHelper(this)

        setContent {
            MaterialTheme {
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