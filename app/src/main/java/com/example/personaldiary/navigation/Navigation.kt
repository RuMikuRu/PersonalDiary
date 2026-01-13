package com.example.personaldiary.navigation

import com.example.personaldiary.ui.utility.FabType

sealed interface Navigation {
    val fab: FabType
    object Home: Navigation {
        override val fab: FabType
            get() = FabType.Create
    }

    object CreateNote: Navigation {
        override val fab: FabType
            get() = FabType.Expandable
    }

    data class DetailNote(val id: Long): Navigation {
        override val fab: FabType
            get() = FabType.None
    }
}