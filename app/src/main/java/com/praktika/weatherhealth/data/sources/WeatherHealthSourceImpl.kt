package com.praktika.weatherhealth.data.sources

import android.Manifest
import androidx.annotation.RequiresPermission
import com.praktika.weatherhealth.data.dto.DiaryEntryDto
import com.praktika.weatherhealth.data.dto.PredictionDto
import com.praktika.weatherhealth.data.dto.WeatherHealthPredictResult
import com.praktika.weatherhealth.platform.location.LocationManager
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class WeatherHealthSourceImpl(
    private val httpClient: HttpClient,
    private val locationManager: LocationManager,
    private val datetimeProvider: DateProvider
) : WeatherHealthSource {
    private val _predictions =
        MutableStateFlow<Result<List<PredictionDto>>>(Result.success(emptyList()))

    override val predictions: StateFlow<Result<List<PredictionDto>>> =
        _predictions.asStateFlow()

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    override suspend fun loadPredictions(userId: String): Result<Unit> {
        return try {
            val locationData = locationManager.getCurrentLocation()

            val result = httpClient.get("$BASE_URL/$userId/predict") {
                parameter("latitude", locationData.latitude)
                parameter("longitude", locationData.longitude)
            }

            val predictions = result.body<WeatherHealthPredictResult>().predictions

            _predictions.update { Result.success(predictions) }

            Result.success(Unit)
        } catch (e: Exception) {
            _predictions.update { Result.failure(e) }
            Result.failure(e)
        }
    }

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    override suspend fun createDiaryEntry(
        userId: String,
        diaryEntry: DiaryEntryDto
    ): Result<Unit> {
        return try {
            val datetimeInfo = datetimeProvider.nowDiaryDate()
            val diaryEntry = diaryEntry.copy(
                localDate = datetimeInfo.localDate,
                localTime = datetimeInfo.localTime,
                hour = datetimeInfo.hour,
                timeOfDay = datetimeInfo.timeOfDay.name
            )

            val locationData = locationManager.getCurrentLocation()

            val result = httpClient.post("$BASE_URL/$userId/diary") {
                parameter("latitude", locationData.latitude)
                parameter("longitude", locationData.longitude)
                contentType(ContentType.Application.Json)
                setBody(diaryEntry)
            }

            val predictions = result.body<WeatherHealthPredictResult>().predictions
            _predictions.update { Result.success(predictions) }

            Result.success(Unit)
        } catch (e: Exception) {
            _predictions.update { Result.failure(e) }
            Result.failure(e)
        }
    }


    companion object {
        const val BASE_URL = "https://weatherhealth.sytes.net/api"
    }
}