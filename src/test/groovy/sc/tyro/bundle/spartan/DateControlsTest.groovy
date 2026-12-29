/*
 * Copyright © ${year} Ovea (d.avenante@gmail.com)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package sc.tyro.bundle.spartan

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import sc.tyro.bundle.html5.P
import sc.tyro.bundle.spartan.component.data.Calendar
import sc.tyro.bundle.spartan.component.data.DatePicker

import static sc.tyro.bundle.spartan.SpartanDsl.*
import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class DateControlsTest {
    @Test
    void 'navigate months and select a day in Spartan Calendar'() {
        visit "${BASE_URL}calendar"

        Calendar cal = calendar('#demo-calendar')
        cal.should { be visible }
        assert cal.monthLabel().contains('June 2026')

        cal.nextMonth()
        waitUntil { cal.monthLabel().contains('July 2026') }

        cal.selectDay(15)
        waitUntil { cal.selectedDay() == 15 }
        ($('#calendar-selected') as P).should { have text('Selected: 2026-7-15') }
    }

    @Test
    void 'open Spartan DatePicker popover and select a date'() {
        visit "${BASE_URL}date-picker"

        DatePicker dp = datePicker('#demo-date-picker')
        dp.should {
            be visible
            have value('')
        }

        Calendar cal = dp.open()
        cal.should { be visible }
        cal.selectDay(20)

        cal.should { be hidden }
        dp.should { have value(contains('2026')) }
        ($('#date-picker-selected') as P).should { have text('Selected: 2026-6-20') }
    }
}
