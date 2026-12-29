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

import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import sc.tyro.bundle.html5.P
import sc.tyro.core.component.field.RangeField

import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class SliderTest {
    @BeforeEach
    void open() {
        visit "${BASE_URL}slider"
    }

    @Test
    void 'read bounds and update slider value via Tyro DSL'() {
        RangeField volume = findByLabel('Volume', RangeField, null)
        volume.should {
            be visible
            be enabled
            have value(50)
            have minimum(0)
            have maximum(100)
            be inRange
        }

        fill volume with 75
        volume.should { have value(75) }
        ($('#volume-value') as P).should { have text('Value: 75') }

        volume.value(null)
        volume.should { have value(75) }

        RangeField locked = findByLabel('Locked Level', RangeField, null)
        locked.should { be disabled; have value(30) }
        locked.value(90)
        locked.should { have value(30) }

        RangeField large = findByLabel('Large Range', RangeField, null)
        fill large with 750
        large.should { have value(750) }
        clear large
        large.should { have value(0) }
    }
}
