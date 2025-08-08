package com.example.postoffice.feature.domain.util

import kotlinx.datetime.LocalDate

class DateConverter {
    fun convertDateFormat(inputDate: String): String {
        return try {
            // 1. Parse the string directly into a kotlinx.datetime.LocalDate object.
            //    The library's default parser understands the ISO 8601 format (yyyy-MM-dd).
            val date = LocalDate.parse(inputDate)

            // 2. Extract the components.
            val day = date.dayOfMonth
            val month = date.monthNumber
            val year = date.year

            // 3. Manually format the string, ensuring two digits for day and month.
            //    padStart is used to add a leading zero if needed (e.g., 7 -> "07").
            val formattedDay = day.toString().padStart(2, '0')
            val formattedMonth = month.toString().padStart(2, '0')

            "$formattedDay-$formattedMonth-$year"
        } catch (e: Exception) {
            // If parsing fails, return the original input or handle the error appropriately.
            e.printStackTrace()
            inputDate
        }
    }
}