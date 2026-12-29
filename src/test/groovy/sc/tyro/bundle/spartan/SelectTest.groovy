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
import sc.tyro.core.component.Button
import sc.tyro.core.component.Dropdown

import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class SelectTest {
    @BeforeEach
    void open() {
        visit "${BASE_URL}select"
    }

    @Test
    void 'select option through CDK overlay, including special chars, disabled option, and groups'() {
        assert findAll(Button).size() >= 4

        Dropdown fruit = dropdown('Fruit')
        fruit.should {
            be visible
            be enabled
            be empty
        }

        on fruit select 'Apple'
        fruit.should {
            be filled
            have selectedItem('Apple')
        }

        on fruit select "Chef's Special"
        fruit.should { have selectedItem("Chef's Special") }

        fruit.item('Durian').should { be disabled }

        Dropdown tz = dropdown('Timezone')
        tz.should { have groups('North America', 'Europe') }

        Dropdown locked = dropdown('Locked Select')
        locked.should { be disabled }
        long start = System.currentTimeMillis()
        assert locked.items().empty
        assert (System.currentTimeMillis() - start) < 1000L

        Dropdown tags = dropdown('Tags')
        tags.should { be visible; be enabled }
        on tags select 'Groovy'
        on tags select 'Spartan'
        tags.should { have selectedItems('Groovy', 'Spartan') }
    }
}
