package com.example.ukol2.navigation

interface INavigationRouter {
    fun navigateToHome()
    fun navigateToAddTrip()
    fun navigateToStatistics()

    fun returnBack()
}