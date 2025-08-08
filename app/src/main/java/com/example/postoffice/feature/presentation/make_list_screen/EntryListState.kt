package com.example.postoffice.feature.presentation.make_list_screen

import com.example.postoffice.feature.domain.model.EntryWithAccountName

data class EntryListState (
    val entries : List<EntryWithAccountName> = emptyList(),
    val isSelectionMode : Boolean = false,
    val selectedIds : Set<Int> = emptySet()
)