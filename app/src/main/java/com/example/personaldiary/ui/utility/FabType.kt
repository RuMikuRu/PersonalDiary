package com.example.personaldiary.ui.utility

sealed interface FabType {
    object Create: FabType
    object Expandable: FabType
    object None: FabType
}