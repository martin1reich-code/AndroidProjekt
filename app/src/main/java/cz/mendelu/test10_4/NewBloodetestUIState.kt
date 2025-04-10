package cz.mendelu.test10_4

sealed class NewBloodetestUIState {
    class Loading : NewBloodetestUIState()
    class DataChanged(val data: NewTestData) : NewBloodetestUIState()
    class TaskSaved : NewBloodetestUIState()

}