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

import sc.tyro.bundle.spartan.internal.SpartanDom
import sc.tyro.core.component.Item
import sc.tyro.core.input.MouseModifiers
import sc.tyro.core.support.CustomSelectable
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Menu Item ({@code [hlmDropdownMenuItem]}, checkbox/radio items).
 */
@CssIdentifier('[data-slot="dropdown-menu-item"], [data-slot="dropdown-menu-checkbox-item"], [data-slot="dropdown-menu-radio-item"]')
class MenuItem extends Item implements CustomSelectable {
    @Override
    Object value() {
        provider.eval(id(), """(() => {
            const clone = it.cloneNode(true);
            clone.querySelectorAll('[data-slot="dropdown-menu-shortcut"]').forEach(n => n.remove());
            return clone.textContent.replace(/\\s+/g, ' ').trim();
        })()""") ?: ''
    }

    @Override
    boolean selected() {
        provider.check(id(), "it.getAttribute('aria-checked') === 'true' || it.getAttribute('data-state') === 'checked'")
    }

    @Override
    boolean enabled() {
        !SpartanDom.isAriaOrDataDisabled(provider, id())
    }

    @Override
    boolean selectSelf() {
        provider.click(this, [MouseModifiers.LEFT, MouseModifiers.SINGLE], [])
        true
    }
}
