package com.praktika.weatherhealth.presentation.events

import com.praktika.weatherhealth.domain.enums.ActivityLevel
import com.praktika.weatherhealth.domain.enums.Symptom

sealed class CreateDiaryEntryPageEvents {
    object OnSave : CreateDiaryEntryPageEvents()
    object OnGoBack : CreateDiaryEntryPageEvents()
    object OnOpenSymptoms : CreateDiaryEntryPageEvents()
    object OnOpenAdditional : CreateDiaryEntryPageEvents()

    data class OnChangeWellbeingScore(val wellbeingScore: Int) : CreateDiaryEntryPageEvents()
    data class OnWaterChange(val litres: Float) : CreateDiaryEntryPageEvents()
    data class OnCoffeeCupsChange(val cups: Int) : CreateDiaryEntryPageEvents()
    data class OnSymptomsChange(val symptom: Symptom) : CreateDiaryEntryPageEvents()
    data class OnChangeMedicationsTaken(val medicationsTaken: Boolean) :
        CreateDiaryEntryPageEvents()
    data class OnSleepHoursChange(val hours: Double): CreateDiaryEntryPageEvents()

    data class OnPulseChange(val pulse: Int): CreateDiaryEntryPageEvents()
    data class OnStressScoreChange(val stressScore: Int): CreateDiaryEntryPageEvents()
    data class OnActivityLevelChange(val activityLevel: ActivityLevel): CreateDiaryEntryPageEvents()

}