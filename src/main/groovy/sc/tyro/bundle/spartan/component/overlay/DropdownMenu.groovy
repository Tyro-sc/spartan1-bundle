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
package sc.tyro.bundle.spartan.component.overlay

import sc.tyro.core.By
import sc.tyro.core.ComponentException
import sc.tyro.core.component.Component
import sc.tyro.core.component.Item
import sc.tyro.core.support.Selectable
import sc.tyro.core.support.property.ItemSupport
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Dropdown Menu overlay content ({@code hlm-dropdown-menu}).
 */
@CssIdentifier('[data-slot="dropdown-menu"]')
class DropdownMenu extends Component implements ItemSupport, Selectable {
    private static final String MENU_ITEM_SELECTOR =
            ':is([data-slot="dropdown-menu-item"], [data-slot="dropdown-menu-checkbox-item"], [data-slot="dropdown-menu-radio-item"])'

    @Override
    List<Item> items() {
        provider.findAll(MenuItem, By.expression('[id="' + id() + '"] ' + MENU_ITEM_SELECTOR)) as List<Item>
    }

    @Override
    Item item(String value) {
        Item found = items().find { it.value() == value }
        if (found == null) {
            throw new ComponentException("Menu item '${value}' not found in Spartan ${getClass().simpleName}")
        }
        found
    }
}
