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
import sc.tyro.core.component.Item
import sc.tyro.core.support.Selectable
import sc.tyro.core.support.property.ItemSupport
import sc.tyro.core.support.property.TextSupport
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Tabs ({@code hlm-tabs} or {@code [hlmTabs]}).
 */
@CssIdentifier('[data-slot="tabs"]')
class Tabs extends Component implements ItemSupport, Selectable, TextSupport {
    @Override
    List<Item> items() {
        provider.findAll(Tab, By.expression('[id="' + id() + '"] [data-slot="tabs-trigger"]')) as List<Item>
    }

    @Override
    Item item(String value) {
        Item found = items().find { it.value() == value }
        if (found == null) {
            throw new ComponentException("Tab '${value}' not found in Spartan Tabs")
        }
        found
    }

    @Override
    String text() {
        provider.eval(id(), """(() => {
            const active = it.querySelector('[data-slot="tabs-content"]:not([hidden])');
            return active ? active.textContent.replace(/\\s+/g, ' ').trim() : '';
        })()""") ?: ''
    }
}
