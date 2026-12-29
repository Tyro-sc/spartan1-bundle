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
import sc.tyro.bundle.spartan.component.navigation.Command

import static sc.tyro.bundle.spartan.SpartanDsl.*
import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class CommandTest {
    @Test
    void 'filter command palette items, verify empty state, and select filtered item'() {
        visit "${BASE_URL}command"

        Command cmd = command('#app-command')
        cmd.should {
            be visible
            have groups('Suggestions', 'Settings')
            have visibleItems('Calendar', 'Search Emoji', 'Calculator', 'Profile', 'Billing')
            be filled
        }

        cmd.search('zzzzz')
        cmd.should {
            be empty
        }

        cmd.clearSearch()
        cmd.should {
            be filled
            have visibleItems('Calendar', 'Search Emoji', 'Calculator', 'Profile', 'Billing')
        }

        cmd.search('Calc')
        cmd.should {
            be filled
            have visibleItems('Calculator')
        }

        on cmd select 'Calculator'
        ($('#command-selected') as P).should { have text('Executed: Calculator') }
    }
}
