package com.praktika.weatherhealth.data.mappers

import android.location.Geocoder
import android.os.Build
import androidx.annotation.RequiresApi
import com.google.firebase.Timestamp
import com.praktika.weatherhealth.data.dto.UserDto
import com.praktika.weatherhealth.domain.model.User
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant


class UserMapper(
    private val geoCoder: Geocoder,
) {

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    suspend fun toDomain(user: UserDto): User {
        val location = getCountryCity(user.latitude, user.longitude)

        return User(
            id = user.id,
            email = user.email,
            name = user.name,
            healthCategory = user.health_category.toUserHealthCategory(),
            meteosensitivityScore = user.meteosensitivity_score,
            country = location?.country,
            city = location?.city,
            createdAt = Instant.fromEpochSeconds(
                epochSeconds = user.createdAt.seconds,
                nanosecondAdjustment = user.createdAt.nanoseconds.toLong()
            ).toLocalDateTime(TimeZone.currentSystemDefault()).date,
            birthDate = Instant.fromEpochSeconds(
                epochSeconds = user.birthDate.seconds,
                nanosecondAdjustment = user.birthDate.nanoseconds.toLong()
            ).toLocalDateTime(TimeZone.currentSystemDefault()).date,
            profileFilled = user.profileFilled
        )
    }

    fun toDto(user: User): UserDto {
        return UserDto(
            id = user.id,
            email = user.email,
            name = user.name,
            health_category = user.healthCategory.name,
            meteosensitivity_score = user.meteosensitivityScore,
            createdAt = user.createdAt?.let { createdAt ->
                val instant =
                    createdAt.atStartOfDayIn(TimeZone.currentSystemDefault())
                Timestamp (instant.epochSeconds, instant.nanosecondsOfSecond)
            } ?: Timestamp.now(),
            birthDate = user.birthDate?.let { createdAt ->
                val instant =
                    createdAt.atStartOfDayIn(TimeZone.currentSystemDefault())
                Timestamp (instant.epochSeconds, instant.nanosecondsOfSecond)
            } ?: Timestamp.now(),
            profileFilled = user.profileFilled)
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    private suspend fun getCountryCity(
        latitude: Double,
        longitude: Double,
    ): LocationInfo? = kotlinx.coroutines.suspendCancellableCoroutine { continuation ->

        geoCoder.getFromLocation(latitude, longitude, 1) { addresses ->
            val address = addresses.firstOrNull()

            val result = address?.let {
                LocationInfo(
                    country = it.countryName,
                    city = it.locality
                )
            }

            if (continuation.isActive) {
                continuation.resume(result) {}
            }
        }
    }

    data class LocationInfo(
        val country: String?,
        val city: String?,
    )
}