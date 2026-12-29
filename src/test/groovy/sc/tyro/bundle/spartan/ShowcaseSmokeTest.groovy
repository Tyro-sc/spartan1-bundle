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
import sc.tyro.bundle.html5.table.Table
import sc.tyro.core.component.datagrid.DataGrid
import sc.tyro.core.component.field.TextField

import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class ShowcaseSmokeTest {
    @Test
    void 'root redirect, sidebar navigation, and deep link render showcase pages'() {
        visit BASE_URL

        button('Save').should {
            be visible
            be enabled
        }

        TextField name = field('Full Name')
        fill name with 'Ada Lovelace'
        name.should { have value('Ada Lovelace') }

        clickOn button('Save')
        ($('#saved-status') as P).should { have text('Saved: Ada Lovelace') }

        DataGrid grid = $('#native-table') as Table
        grid.should { have 2.rows }

        clickOn link('Checkbox')
        heading('Checkbox').should { be visible }

        clickOn link('Switch')
        heading('Switch').should { be visible }
    }
}
