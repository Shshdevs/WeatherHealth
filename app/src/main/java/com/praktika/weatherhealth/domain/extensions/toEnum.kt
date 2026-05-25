package com.praktika.weatherhealth.domain.extensions

inline fun <reified T : Enum<T>> String.toEnumOrNull(): T? {
    return enumValues<T>().firstOrNull { it.name == this }
}

inline fun <reified T : Enum<T>> String.toEnumOrDefault(
    default: T
): T {
    return toEnumOrNull<T>() ?: default
}