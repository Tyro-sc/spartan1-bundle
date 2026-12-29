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
import sc.tyro.core.component.Group
import sc.tyro.core.component.Item
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Command Group ({@code hlm-command-group}).
 */
@CssIdentifier('[data-slot="command-group"]')
class CommandGroup extends Group {
    @Override
    Object value() {
        provider.eval(id(), "it.querySelector('[data-slot=\"command-group-label\"]')?.textContent?.replace(/\\s+/g, ' ')?.trim() || ''") ?: ''
    }

    @Override
    List<Item> items() {
        provider.findAll(CommandItem, By.expression('[id="' + id() + '"] [data-slot="command-item"]')) as List<Item>
    }

    @Override
    Item item(String value) {
        Item found = items().find { it.value() == value }
        if (found == null) {
            throw new ComponentException("Command item '${value}' not found in Spartan CommandGroup '${this.value()}'")
        }
        found
    }
}
