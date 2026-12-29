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
import sc.tyro.core.component.Switch

import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class SwitchTest {
    @BeforeEach
    void open() {
        visit "${BASE_URL}switch"
    }

    @Test
    void 'switch on, switch off, and verify disabled state'() {
        Switch sw = findByLabel('Airplane Mode', Switch, null)
        sw.should {
            be visible
            be enabled
            be off
        }

        switchOn sw
        sw.should { be on }

        switchOff sw
        sw.should { be off }

        findByLabel('Notifications', Switch, null).should { be on }
        findByLabel('Locked Setting', Switch, null).should { be disabled }
        assert findAll(Switch).size() == 3
    }
}
