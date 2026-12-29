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
import sc.tyro.bundle.spartan.component.disclosure.Tabs

import static sc.tyro.bundle.spartan.SpartanDsl.*
import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class TabsTest {
    @BeforeEach
    void open() {
        visit "${BASE_URL}tabs"
    }

    @Test
    void 'select tabs, verify active panel text, and verify disabled tab'() {
        Tabs settings = tabs('#settings-tabs')
        settings.should {
            be visible
            have selectedItem('Account')
            have text('Manage your account profile settings.')
        }

        on settings select 'Password'
        settings.should {
            have selectedItem('Password')
            have text('Change your password and security options.')
        }

        settings.item('Billing').should { be disabled }
    }
}
