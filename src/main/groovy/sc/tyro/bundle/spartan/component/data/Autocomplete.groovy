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
package sc.tyro.bundle.spartan.component.data

import sc.tyro.bundle.html5.input.InputTypeText
import sc.tyro.core.By
import sc.tyro.core.ComponentException
import sc.tyro.core.Tyro
import sc.tyro.core.component.Component
import sc.tyro.core.component.Item
import sc.tyro.core.support.Selectable
import sc.tyro.core.support.property.ItemSupport
import sc.tyro.core.support.property.ValueSupport
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Autocomplete ({@code hlm-autocomplete}).
 */
@CssIdentifier('[data-slot="autocomplete"]')
class Autocomplete extends Component implements ItemSupport, Selectable, ValueSupport {
    void search(String query) {
        InputTypeText input = inputField()
        input.clear()
        if (query) {
            Tyro.fill(input).with(query)
        }
    }

    @Override
    Object value() {
        provider.eval(id(), "it.querySelector('input')?.value ?? ''") ?: ''
    }

    @Override
    List<Item> items() {
        String controlsId = provider.eval(id(), "it.querySelector('input')?.getAttribute('aria-controls') || ''")
        if (!controlsId && !provider.check(id(), "it.querySelector('input')?.getAttribute('aria-expanded') === 'true'")) {
            return Collections.emptyList()
        }
        String selector = controlsId
                ? '[id="' + controlsId.replace('\\', '\\\\').replace('"', '\\"') + '"] [data-slot="autocomplete-item"]'
                : '[data-slot="autocomplete-list"] [data-slot="autocomplete-item"]'
        provider.findAll(AutocompleteItem, By.expression(selector)) as List<Item>
    }

    @Override
    Item item(String value) {
        Item found = items().find { it.value() == value }
        if (found == null) {
            throw new ComponentException("Option '${value}' not found in Spartan Autocomplete")
        }
        found
    }

    private InputTypeText inputField() {
        provider.find(InputTypeText, By.expression('[id="' + id() + '"] input'))
    }
}
