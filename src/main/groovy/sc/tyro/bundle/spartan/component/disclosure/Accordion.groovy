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
package sc.tyro.bundle.spartan.component.disclosure

import sc.tyro.core.By
import sc.tyro.core.ComponentException
import sc.tyro.core.component.Component
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Accordion ({@code hlm-accordion} or {@code [hlmAccordion]}).
 */
@CssIdentifier('[data-slot="accordion"]')
class Accordion extends Component {
    List<AccordionItem> items() {
        provider.findAll(AccordionItem, By.expression('[id="' + id() + '"] [data-slot="accordion-item"]'))
    }

    AccordionItem item(String title) {
        AccordionItem found = items().find { it.title() == title }
        if (found == null) {
            throw new ComponentException("AccordionItem '${title}' not found in Spartan Accordion")
        }
        found
    }
}
