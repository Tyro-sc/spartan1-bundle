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
package sc.tyro.bundle.spartan.component.form

import sc.tyro.bundle.spartan.internal.SpartanDom
import sc.tyro.core.By
import sc.tyro.core.ComponentException
import sc.tyro.core.component.Component
import sc.tyro.core.component.Item
import sc.tyro.core.support.Selectable
import sc.tyro.core.support.UnSelectable
import sc.tyro.core.support.property.ItemSupport
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Toggle Group ({@code hlm-toggle-group}).
 */
@CssIdentifier('[data-slot="toggle-group"]')
class ToggleGroup extends Component implements ItemSupport, Selectable, UnSelectable {
    @Override
    List<Item> items() {
        provider.findAll(ToggleGroupItem, By.expression('[id="' + id() + '"] [data-slot="toggle-group-item"]')) as List<Item>
    }

    @Override
    Item item(String value) {
        Item found = items().find { it.value() == value }
        if (found == null) {
            throw new ComponentException("ToggleGroupItem '${value}' not found in Spartan ToggleGroup")
        }
        found
    }

    @Override
    boolean enabled() {
        !SpartanDom.isAriaOrDataDisabled(provider, id())
    }
}
