package com.nammasantheledger.utils

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object DateUtils {
    private val displayDate = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())
    private val dayLabel = SimpleDateFormat("EEE", Locale.getDefault())
    private val keyFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    data class TimeRange(val start: Long, val end: Long, val label: String = "")

    fun formatDateTime(value: Long): String = displayDate.format(Date(value))

    fun isToday(value: Long): Boolean = todayRange().let { value in it.start..it.end }

    fun isThisWeek(value: Long): Boolean {
        val calendar = Calendar.getInstance()
        calendar.firstDayOfWeek = Calendar.MONDAY
        calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY)
        resetTime(calendar)
        val start = calendar.timeInMillis
        calendar.add(Calendar.DAY_OF_WEEK, 6)
        calendar.set(Calendar.HOUR_OF_DAY, 23)
        calendar.set(Calendar.MINUTE, 59)
        calendar.set(Calendar.SECOND, 59)
        calendar.set(Calendar.MILLISECOND, 999)
        return value in start..calendar.timeInMillis
    }

    fun todayRange(): TimeRange {
        val calendar = Calendar.getInstance()
        resetTime(calendar)
        val start = calendar.timeInMillis
        calendar.set(Calendar.HOUR_OF_DAY, 23)
        calendar.set(Calendar.MINUTE, 59)
        calendar.set(Calendar.SECOND, 59)
        calendar.set(Calendar.MILLISECOND, 999)
        return TimeRange(start, calendar.timeInMillis)
    }

    fun todayKey(): String = keyFormat.format(Date())

    fun lastSevenDays(): List<TimeRange> {
        val base = Calendar.getInstance()
        return (6 downTo 0).map { offset ->
            val calendar = base.clone() as Calendar
            calendar.add(Calendar.DAY_OF_YEAR, -offset)
            resetTime(calendar)
            val start = calendar.timeInMillis
            val label = dayLabel.format(calendar.time)
            calendar.set(Calendar.HOUR_OF_DAY, 23)
            calendar.set(Calendar.MINUTE, 59)
            calendar.set(Calendar.SECOND, 59)
            calendar.set(Calendar.MILLISECOND, 999)
            TimeRange(start, calendar.timeInMillis, label)
        }
    }

    private fun resetTime(calendar: Calendar) {
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
    }
}
