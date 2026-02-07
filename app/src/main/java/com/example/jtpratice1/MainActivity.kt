package com.example.jtpratice1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.jtpratice1.ui.theme.JTPratice1Theme
import com.example.jtpratice1.uiforbuild.CardAndLayout
import com.example.jtpratice1.uiforbuild.LazyListExample
import com.example.jtpratice1.uiforbuild.LoginPage

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JTPratice1Theme {
                AppNavigation()


            }
        }
    }



}
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            LazyListExample(navController)

        }
        composable("login") {
            LoginPage(navController)
        }
        composable ("page"){

            CardAndLayout()
        }
    }
}
