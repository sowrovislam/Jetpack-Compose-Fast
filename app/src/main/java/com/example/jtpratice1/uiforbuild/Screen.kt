package com.example.jtpratice1.uiforbuild

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Login : Screen("login")
    object Page : Screen("Page")
}
