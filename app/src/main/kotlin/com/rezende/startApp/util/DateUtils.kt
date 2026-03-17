package com.rezende.startApp.util

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class DateUtils {
    companion object {

        private const val DATE_API_FORMAT = "yyyy-MM-dd"
        const val FULL_DATE_API_FORMAT = "yyyy-MM-dd'T'HH:mm:ss"
        private const val DEFAULT_DATE_FORMAT = "dd/MM/yyyy"

        fun getNextYearDate(): String? {
            val calendar = Calendar.getInstance(Locale.getDefault())
            calendar.add(Calendar.YEAR, 1)

            val dateFormated = formatDateToString(
                date = calendar.time
            )

            return dateFormated
        }
        fun getLastTrimesterDate(): String? {
            val calendar = Calendar.getInstance(Locale.getDefault())
            calendar.add(Calendar.MONTH, -3)

            val dateFormated = formatDateToString(
                date = calendar.time
            )

            return dateFormated
        }

        private fun formatDateToString(format: String = DATE_API_FORMAT, date: Date): String? {
            try {
                val dateFormated = SimpleDateFormat(
                    format,
                    Locale.getDefault()
                ).format(date)

                return dateFormated
            } catch (e: Exception) {
                e.printStackTrace()
                return null
            }
        }

        fun formatDate(
            date: String?,
            format: String = DEFAULT_DATE_FORMAT,
            apiFormat: String = DATE_API_FORMAT
        ): String {
            if (date.isNullOrBlank()) {
                throw NullPointerException("date must not be null")
            }

            val inputFormat = SimpleDateFormat(apiFormat, Locale.getDefault())
            val outputFormat = SimpleDateFormat(format, Locale.getDefault())

            try {
                val parsedDate = inputFormat.parse(date)
                if (parsedDate != null) {
                    return outputFormat.format(parsedDate)
                }

                throw NullPointerException("parsedDate must not be null")
            } catch (e: Exception) {
                e.printStackTrace()
                return ""
            }
        }
    }
}