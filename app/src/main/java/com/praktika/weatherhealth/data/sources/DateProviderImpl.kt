package com.praktika.weatherhealth.data.sources

import com.praktika.weatherhealth.domain.enums.TimeOfDay
import com.praktika.weatherhealth.domain.model.DiaryDateInfo
import kotlinx.datetime.*
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

class DateProviderImpl: DateProvider {
    @OptIn(ExperimentalTime::class)
    override fun nowDiaryDate(): DiaryDateInfo {
        val now = Clock.System.now()
        val local = now.toLocalDateTime(TimeZone.currentSystemDefault())

        val hour = local.hour

        return DiaryDateInfo(
            localDate = local.date.toString(),
            localTime = "%02d:%02d".format(local.hour, local.minute),
            hour = hour,
            timeOfDay = hour.toTimeOfDay()
        )
    }

    override fun today(): LocalDate {
        return Clock.System.now()
            .toLocalDateTime(TimeZone.currentSystemDefault())
            .date
    }

    override fun now(): LocalDateTime {
        return Clock.System.now()
            .toLocalDateTime(TimeZone.currentSystemDefault())
    }

    private fun Int.toTimeOfDay(): TimeOfDay {
        return when (this) {
            in 6..11 -> TimeOfDay.MORNING
            in 12..17 -> TimeOfDay.DAY
            in 18..22 -> TimeOfDay.EVENING
            else -> TimeOfDay.NIGHT
        }
    }
}