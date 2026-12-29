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
import sc.tyro.bundle.spartan.component.overlay.HoverCard
import sc.tyro.bundle.spartan.component.overlay.Popover
import sc.tyro.bundle.spartan.component.overlay.Tooltip
import sc.tyro.core.input.Key

import static sc.tyro.bundle.spartan.SpartanDsl.*
import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class FloatingOverlayTest {
    @Test
    void 'open popover on click and dismiss with escape'() {
        visit "${BASE_URL}popover"

        clickOn button('Open Popover')
        Popover p = popover()
        p.should {
            be visible
            have text('Popover dimensions and quick settings.')
        }

        type Key.ESCAPE
        p.should { be hidden }
    }

    @Test
    void 'open hover card on hover'() {
        visit "${BASE_URL}hover-card"

        hoveringMouseOn button('@spartan-ng')
        HoverCard hc = hoverCard()
        hc.should {
            be visible
            have text('Accessible Angular UI primitives styled with Tailwind CSS.')
        }
    }

    @Test
    void 'open tooltip on hover'() {
        visit "${BASE_URL}tooltip"

        hoveringMouseOn button('Hover Me')
        Tooltip t = tooltip()
        t.should {
            be visible
            have text('Add to library')
        }
    }
}
