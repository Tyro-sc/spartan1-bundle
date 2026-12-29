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
import sc.tyro.bundle.spartan.component.disclosure.Accordion
import sc.tyro.bundle.spartan.component.disclosure.AccordionItem
import sc.tyro.bundle.spartan.component.disclosure.Collapsible

import static sc.tyro.bundle.spartan.SpartanDsl.*
import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class DisclosureTest {
    @Test
    void 'expand and collapse accordion items including disabled item'() {
        visit "${BASE_URL}accordion"

        Accordion faq = accordion('#faq-accordion')
        faq.should { be visible }
        assert faq.items().size() == 3

        AccordionItem accessible = faq.item('Is it accessible?')
        accessible.should { be collapsed }
        accessible.expand()
        accessible.should {
            be expanded
            have text('Yes. It adheres to the WAI-ARIA design pattern.')
        }
        accessible.collapse()
        accessible.should { be collapsed }

        faq.item('Disabled item').should { be disabled }
    }

    @Test
    void 'expand and collapse collapsible including disabled collapsible'() {
        visit "${BASE_URL}collapsible"

        Collapsible details = collapsible('#details-collapsible')
        details.should {
            be visible
            be enabled
            be collapsed
        }
        details.expand()
        details.should {
            be expanded
            have text('@spartan-ng/brain and sc.tyro:spartan1-bundle')
        }
        details.collapse()
        details.should { be collapsed }

        collapsible('#disabled-collapsible').should { be disabled }
    }
}
