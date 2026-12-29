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
import sc.tyro.core.component.CheckBox

import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class CheckBoxTest {
    @BeforeEach
    void open() {
        visit "${BASE_URL}checkbox"
    }

    @Test
    void 'check and uncheck spartan checkbox via Tyro DSL'() {
        CheckBox cb = checkbox('Subscribe to newsletter')
        cb.should {
            be visible
            be enabled
            be unchecked
        }

        check cb
        cb.should { be checked }

        uncheck cb
        cb.should { be unchecked }

        checkbox('Remember me').should { be checked }
    }

    @Test
    void 'disabled, invalid, special-char label, and no duplicate HTML5 matches'() {
        checkbox('Disabled option').should { be disabled }
        checkbox('Required consent').should {
            be invalid
            have errorMessage('You must accept')
        }
        checkbox("Accept 'Terms' & \"Privacy\"").should { be unchecked }
        assert findAll(CheckBox).size() == 6
    }
}
