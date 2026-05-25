package com.praktika.weatherhealth.presentation.events

import androidx.compose.ui.text.input.TextFieldValue
import com.praktika.weatherhealth.domain.enums.UserHealthCategory

sealed class OnboardingFormEvents {
    data class OnNameChanged(val name: String): OnboardingFormEvents()
    data class OnBirthDateChange(val birthDate: TextFieldValue): OnboardingFormEvents()
    data class OnSelectUserHealthCategory(val category: UserHealthCategory): OnboardingFormEvents()

    data class OnMeteosensitivityChange(val score: Int): OnboardingFormEvents()
    object OnSubmit: OnboardingFormEvents()
    object OnChangeCategoryDropDownExpanded: OnboardingFormEvents()

}