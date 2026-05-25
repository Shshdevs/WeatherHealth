package com.praktika.weatherhealth.data.mappers

import com.praktika.weatherhealth.data.dto.UserStatsDto
import com.praktika.weatherhealth.domain.model.DatedWellbeingScores
import com.praktika.weatherhealth.domain.model.RatedRiskReason
import com.praktika.weatherhealth.domain.model.RatedSymptom
import com.praktika.weatherhealth.domain.model.UserStats
import kotlinx.datetime.LocalDate

fun UserStatsDto.toDomain() = UserStats(
    ratedRiskReasons = ratedRiskReasons.mapNotNull {
        it.riskReason.toRiskReasonOrNull()
            ?.let { riskReason -> RatedRiskReason(it.count, riskReason) }
    },
    symptomsRated = symptomsRated.mapNotNull {
        it.symptom.toSymptomOrNull()?.let { symptom -> RatedSymptom(it.count, symptom) }
    },
    datedWellbeingScores = datedWellbeingScores.map { (date, score) ->
        DatedWellbeingScores(
            LocalDate.parse(date),
            score
        )
    },
)
