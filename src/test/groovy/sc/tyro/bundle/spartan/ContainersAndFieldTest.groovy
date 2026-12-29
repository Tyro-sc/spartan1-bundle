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
import sc.tyro.bundle.spartan.component.feedback.Avatar
import sc.tyro.bundle.spartan.component.feedback.Card
import sc.tyro.bundle.spartan.component.feedback.Field

import static sc.tyro.bundle.spartan.SpartanDsl.*
import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class ContainersAndFieldTest {
    @Test
    void 'read Spartan Card title and description'() {
        visit "${BASE_URL}card"

        Card c = card('#project-card')
        c.should {
            be visible
            have title('Create project')
            have text('Deploy your new project in one-click.')
        }
    }

    @Test
    void 'read Spartan Avatar fallback text'() {
        visit "${BASE_URL}avatar"

        Avatar a = avatar('#user-avatar')
        a.should {
            be visible
            have text('DA')
        }
    }

    @Test
    void 'assert Spartan Field label, error message, and valid state'() {
        visit "${BASE_URL}field"

        Field f = formField('#email-field')
        f.should {
            be visible
            have label('Email')
            have text('We will never share your email.')
            have errorMessage('Please enter a valid email address.')
            be invalid
        }

        clickOn button('Toggle Invalid')
        f.should {
            be valid
            have errorMessage('')
        }
    }
}
