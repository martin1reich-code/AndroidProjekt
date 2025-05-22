package pef.mendelu.exam_20250522.xreich

import cz.mendelu.pef.database.Knowledge


/*
UI state je vzdy data class a vsechny atributy jsou v
konstruktoru.
Duvod: data class ma metodu copy(). Takze je mozne objekt jednoduse kopirovat.
 */
data class AddUIState(
    var knowlege: Knowledge = Knowledge(question = "", answer = ""),
    var taskTextError: Int? = null,
    var loading: Boolean = true,
    var taskSaved: Boolean = false,
    var taskDeleted: Boolean = false
)