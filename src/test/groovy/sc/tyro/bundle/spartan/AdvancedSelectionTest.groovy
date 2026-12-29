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
import sc.tyro.bundle.spartan.component.data.Autocomplete
import sc.tyro.bundle.spartan.component.data.Combobox

import static sc.tyro.bundle.spartan.SpartanDsl.*
import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class AdvancedSelectionTest {
    @Test
    void 'search and select an option in Spartan Autocomplete'() {
        visit "${BASE_URL}autocomplete"

        Autocomplete ac = autocomplete('#framework-autocomplete')
        ac.should { be visible }

        ac.search('Ang')
        ac.should { have visibleItems('Angular') }

        on ac select 'Angular'
        ac.should { have value('Angular') }
        ($('#autocomplete-value') as P).should { have text('Selected: Angular') }
    }

    @Test
    void 'search and select an option in Spartan Combobox'() {
        visit "${BASE_URL}combobox"

        Combobox cb = combobox('#fruit-combobox')
        cb.should { be visible }

        cb.search('Blue')
        cb.should { have visibleItems('Blueberry') }

        on cb select 'Blueberry'
        cb.should { have value('Blueberry') }
        ($('#combobox-value') as P).should { have text('Selected: Blueberry') }
    }
}
