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
import sc.tyro.bundle.spartan.component.form.Toggle
import sc.tyro.bundle.spartan.component.form.ToggleGroup

import static sc.tyro.bundle.spartan.SpartanDsl.*
import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class ToggleTest {
    @BeforeEach
    void open() {
        visit "${BASE_URL}toggle"
    }

    @Test
    void 'toggle standalone button and single or multiple toggle groups'() {
        Toggle bold = toggle('Bold')
        bold.should {
            be visible
            be enabled
            be off
        }

        switchOn bold
        bold.should { be on }

        switchOff bold
        bold.should { be off }

        toggle('Disabled Toggle').should { be disabled }

        ToggleGroup alignment = toggleGroup('#alignment-group')
        alignment.should { have selectedItem('Left') }
        on alignment select 'Center'
        alignment.should { have selectedItem('Center') }
        on alignment select 'Right'
        alignment.should { have selectedItem('Right') }

        ToggleGroup formatting = toggleGroup('#formatting-group')
        formatting.should { have selectedItems('Bold') }
        on formatting select 'Italic'
        formatting.should { have selectedItems('Bold', 'Italic') }
        on formatting unselect 'Bold'
        formatting.should { have selectedItems('Italic') }
    }
}
