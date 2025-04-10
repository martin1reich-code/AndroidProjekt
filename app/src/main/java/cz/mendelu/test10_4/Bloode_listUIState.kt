package cz.mendelu.test10_4

import cz.mendelu.pef.test10_4.database.Blode_test


sealed class Bloode_listUIState {
    class Default : Bloode_listUIState()
    class Success(val tests: List<Blode_test>) : Bloode_listUIState()
}