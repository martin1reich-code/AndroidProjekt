package com.example.flags


import cz.mendelu.pef.test10_4.database.Flag


sealed class Welcom_UIState {
    class Default : Welcom_UIState()
    class Success(val flags: List<Flag>) : Welcom_UIState()
}