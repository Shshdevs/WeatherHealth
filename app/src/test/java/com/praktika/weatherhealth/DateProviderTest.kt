package com.praktika.weatherhealth

import com.praktika.weatherhealth.data.sources.DateProviderImpl
import org.junit.Test

class DateProviderTest {
    @Test
    fun `test datetime provider`(){
        val res = DateProviderImpl().nowDiaryDate()
        print(res)
        assert(res.timeOfDay.name == "MORNING")
    }
}