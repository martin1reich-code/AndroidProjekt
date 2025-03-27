package com.example.ukol1.navigation

sealed class Destination(val route: String) {
    object WelcomeScreen : Destination("welcome")
    object FinalScreen: Destination("final")
}