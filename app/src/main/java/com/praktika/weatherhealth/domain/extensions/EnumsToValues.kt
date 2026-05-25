package com.praktika.weatherhealth.domain.extensions

import com.praktika.weatherhealth.domain.enums.ActivityLevel

fun ActivityLevel.toScore(): Int {
    return when (this) {
        ActivityLevel.NONE -> 0
        ActivityLevel.LOW -> 1
        ActivityLevel.MEDIUM -> 2
        ActivityLevel.HIGH -> 3
        ActivityLevel.VERY_ACTIVE -> 4
    }
}

fun Int.toActivityLevel(): ActivityLevel {
    return when (this.coerceIn(0, 4)) {
        0 -> ActivityLevel.NONE
        1 -> ActivityLevel.LOW
        2 -> ActivityLevel.MEDIUM
        3 -> ActivityLevel.HIGH
        else -> ActivityLevel.VERY_ACTIVE
    }
}