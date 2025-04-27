package com.example.ukol2.navigation

sealed class Destination(val route: String) {
    object HomeScreen : Destination("home")
    object AddTripScreen : Destination("add_trip")
    object StatisticsScreen : Destination("statistics")
}