package com.praktika.weatherhealth.presentation.events

import androidx.compose.ui.text.input.TextFieldValue
import com.praktika.weatherhealth.domain.enums.UserHealthCategory

sealed class ProfileSettingsCardEvents : ProfilePageEvents() {
    data class OnNameChanged(val name: String): ProfileSettingsCardEvents()
    data class OnBirthDateChange(val birthDate: TextFieldValue): ProfileSettingsCardEvents()
    data class OnSelectUserHealthCategory(val category: UserHealthCategory): ProfileSettingsCardEvents()

    data class OnMeteosensitivityChange(val score: Int): ProfileSettingsCardEvents()
    object OnSubmit: ProfileSettingsCardEvents()
    object OnChangeCategoryDropDownExpanded: ProfileSettingsCardEvents()
}