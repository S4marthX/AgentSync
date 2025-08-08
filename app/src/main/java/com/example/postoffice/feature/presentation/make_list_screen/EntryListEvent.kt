package com.example.postoffice.feature.presentation.make_list_screen


sealed class EntryListEvent {

    data class DeleteMultipleEntries(val eventIdList : List<Int>) : EntryListEvent()
    data class ToggleSelection(val entryId : Int) : EntryListEvent()

}