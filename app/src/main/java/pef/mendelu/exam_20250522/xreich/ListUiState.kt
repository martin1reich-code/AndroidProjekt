package pef.mendelu.exam_20250522.xreich

import cz.mendelu.pef.database.Knowledge


sealed class ListUiState {
    class Default : ListUiState()
    class Success(val knowledge: List<Knowledge>) : ListUiState()
}