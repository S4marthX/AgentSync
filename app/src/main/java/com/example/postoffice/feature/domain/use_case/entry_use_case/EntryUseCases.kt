package com.example.postoffice.feature.domain.use_case.entry_use_case

data class EntryUseCases(
    val addEntry: AddEntry,
    val deleteEntry: DeleteEntry,
    val getEntryById: GetEntryById,
    val getAllEntries: GetAllEntries,
    val getAllEntriesByDate: GetAllEntriesByDate,
    val getEntriesWithAccountById: GetEntriesWithAccountById,
    val getEntriesWithAccountByDate: GetEntriesWithAccountByDate,
    val deleteEntries: DeleteEntries,
    val getAccountByEntryId: GetAccountByEntryId,
    val getLastEntryByAccountId: GetLastEntryByAccountId,
    val getDatesByMonthYear: GetDatesByMonthYear,
    val getEntryForAccountOnDate: GetEntryForAccountOnDate
)