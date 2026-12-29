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
package sc.tyro.bundle.spartan.component.navigation

import sc.tyro.core.By
import sc.tyro.core.ComponentException
import sc.tyro.core.component.Component
import sc.tyro.core.input.MouseModifiers
import sc.tyro.core.support.property.ValueSupport
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Pagination ({@code nav[hlmPagination]} / {@code hlm-pagination}).
 */
@CssIdentifier('[data-slot="pagination"]')
class Pagination extends Component implements ValueSupport {
    @Override
    Object value() {
        currentPage()
    }

    Integer currentPage() {
        String raw = provider.eval(id(), "it.querySelector('[data-slot=\"pagination-link\"][aria-current=\"page\"]')?.textContent?.trim() || ''")
        raw ? Integer.valueOf(raw) : null
    }

    void page(int number) {
        String target = String.valueOf(number)
        Component link = provider.findAll(Component, By.expression('[id="' + id() + '"] [data-slot="pagination-link"]')).find {
            provider.eval(it.id(), "it.textContent.replace(/\\s+/g, ' ').trim()") == target
        }
        if (link == null) {
            throw new ComponentException("Page '${number}' not found in Spartan Pagination")
        }
        provider.click(link, [MouseModifiers.LEFT, MouseModifiers.SINGLE], [])
    }

    void next() {
        Component nextBtn = provider.find(Component, By.expression('[id="' + id() + '"] hlm-pagination-next :is([data-slot="pagination-link"], a, button)'))
        provider.click(nextBtn, [MouseModifiers.LEFT, MouseModifiers.SINGLE], [])
    }

    void previous() {
        Component prevBtn = provider.find(Component, By.expression('[id="' + id() + '"] hlm-pagination-previous :is([data-slot="pagination-link"], a, button)'))
        provider.click(prevBtn, [MouseModifiers.LEFT, MouseModifiers.SINGLE], [])
    }
}
