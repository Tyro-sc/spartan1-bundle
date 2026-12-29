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
import sc.tyro.bundle.spartan.component.form.RadioGroup
import sc.tyro.core.component.Radio

import static sc.tyro.bundle.spartan.SpartanDsl.*
import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class RadioGroupTest {
    @BeforeEach
    void open() {
        visit "${BASE_URL}radio-group"
    }

    @Test
    void 'check radio option and inspect group value and disabled option'() {
        RadioGroup group = radioGroup('#plan-group')
        group.should {
            be visible
            have value('pro')
        }

        Radio free = radio('Free')
        free.should {
            be visible
            be enabled
            be unchecked
        }

        check free
        free.should { be checked }
        group.should { have value('free') }

        Radio enterprise = radio('Enterprise')
        enterprise.should {
            be disabled
            have errorMessage('Contact sales')
        }
        radio('Group Disabled').should { be disabled }
        assert findAll(Radio).size() == 4
    }
}
