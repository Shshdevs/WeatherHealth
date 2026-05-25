package com.praktika.weatherhealth.domain.extensions

import kotlinx.datetime.DayOfWeek
import kotlinx.datetime.LocalDate
import com.praktika.weatherhealth.R
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.minus
import kotlinx.datetime.number
import kotlinx.datetime.plus

fun LocalDate.monthStringRes(): Int {
    return when (month.number) {
        1 -> R.string.month_january
        2 -> R.string.month_february
        3 -> R.string.month_march
        4 -> R.string.month_april
        5 -> R.string.month_may
        6 -> R.string.month_june
        7 -> R.string.month_july
        8 -> R.string.month_august
        9 -> R.string.month_september
        10 -> R.string.month_october
        11 -> R.string.month_november
        else -> R.string.month_december

    }
}

fun DayOfWeek.stringRes(): Int {
    return when (this) {
        DayOfWeek.MONDAY -> R.string.week_monday
        DayOfWeek.TUESDAY -> R.string.week_tuesday
        DayOfWeek.WEDNESDAY -> R.string.week_wednesday
        DayOfWeek.THURSDAY -> R.string.week_thursday
        DayOfWeek.FRIDAY -> R.string.week_friday
        DayOfWeek.SATURDAY -> R.string.week_saturday
        DayOfWeek.SUNDAY -> R.string.week_sunday
    }
}

fun LocalDate.startOfWeek(): LocalDate {
    return this.minus(
        this.dayOfWeek.ordinal,
        DateTimeUnit.Companion.DAY
    )
}

fun LocalDate.nextWeekStart(): LocalDate {
    return this.plus(7, DateTimeUnit.DAY)
}

fun LocalDate.previousWeekStart(): LocalDate {
    return this.minus(7, DateTimeUnit.DAY)
}