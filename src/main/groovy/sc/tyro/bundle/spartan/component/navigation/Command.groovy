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

import sc.tyro.bundle.html5.input.InputTypeText
import sc.tyro.core.By
import sc.tyro.core.ComponentException
import sc.tyro.core.Tyro
import sc.tyro.core.component.Component
import sc.tyro.core.component.Group
import sc.tyro.core.component.Item
import sc.tyro.core.support.Selectable
import sc.tyro.core.support.property.GroupSupport
import sc.tyro.core.support.property.ItemSupport
import sc.tyro.core.support.state.EmptySupport
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Command Palette ({@code hlm-command} or {@code [hlmCommand]}).
 */
@CssIdentifier('[data-slot="command"]')
class Command extends Component implements ItemSupport, GroupSupport, Selectable, EmptySupport {
    void search(String query) {
        InputTypeText input = searchInput()
        input.clear()
        if (query) {
            Tyro.fill(input).with(query)
        }
    }

    void clearSearch() {
        searchInput().clear()
    }

    @Override
    List<Item> items() {
        provider.findAll(CommandItem, By.expression('[id="' + id() + '"] [data-slot="command-item"]')) as List<Item>
    }

    @Override
    Item item(String value) {
        Item found = items().find { it.value() == value }
        if (found == null) {
            throw new ComponentException("Command item '${value}' not found in Spartan Command")
        }
        found
    }

    @Override
    List<Group> groups() {
        provider.findAll(CommandGroup, By.expression('[id="' + id() + '"] [data-slot="command-group"]')) as List<Group>
    }

    @Override
    Group group(String value) {
        Group found = groups().find { it.value() == value }
        if (found == null) {
            throw new ComponentException("Command group '${value}' not found in Spartan Command")
        }
        found
    }

    @Override
    boolean empty() {
        provider.check(id(), "(() => { const el = it.querySelector('[data-slot=\"command-empty\"]'); return Boolean(el && (el.offsetWidth || el.offsetHeight || el.getClientRects().length)); })()") ||
                items().every { !it.visible() }
    }

    private InputTypeText searchInput() {
        provider.find(InputTypeText, By.expression('[id="' + id() + '"] [data-slot="command-input"]'))
    }
}
