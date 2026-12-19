package com.example.kotlin_advansed

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kotlin_advansed.exam.CardScreen
import com.example.kotlin_advansed.exam.ContactScreen
import com.example.kotlin_advansed.exam.Welcome_Screen

@Composable
fun Navigation() {
    val NavController = rememberNavController()
    NavHost(NavController, startDestination = "Welcome_Screen") {

        composable(route = "Welcome_Screen") {
            Welcome_Screen(navController = NavController)
        }

        composable(route = "ContactScreen") {
            ContactScreen(navController = NavController)
        }

        composable(route = "CardScreen") {
        CardScreen(navController = NavController)
        }
    }


}