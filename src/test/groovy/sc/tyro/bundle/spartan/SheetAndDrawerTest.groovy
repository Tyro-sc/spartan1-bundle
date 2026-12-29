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
import sc.tyro.bundle.spartan.component.overlay.Drawer
import sc.tyro.bundle.spartan.component.overlay.Sheet

import static sc.tyro.bundle.spartan.SpartanDsl.*
import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class SheetAndDrawerTest {
    @Test
    void 'open sheet, verify title and description, and close it'() {
        visit "${BASE_URL}sheet"

        clickOn button('Open Sheet')
        Sheet s = sheet()
        s.should {
            be visible
            have title('Edit Settings')
            have text('Adjust your workspace preferences here.')
        }

        close s
        s.should { be hidden }
    }

    @Test
    void 'open drawer, verify title and description, and close it'() {
        visit "${BASE_URL}drawer"

        clickOn button('Open Drawer')
        Drawer d = drawer()
        d.should {
            be visible
            have title('Move Goal')
            have text('Set your daily activity goal.')
        }

        close d
        d.should { be hidden }
    }
}
