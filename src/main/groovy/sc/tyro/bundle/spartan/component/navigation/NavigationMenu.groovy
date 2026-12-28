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
import sc.tyro.core.Tyro
import sc.tyro.core.component.Component
import sc.tyro.core.input.MouseModifiers
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Navigation Menu ({@code nav[hlmNavigationMenu]}).
 */
@CssIdentifier('[data-slot="navigation-menu"]')
class NavigationMenu extends Component {
    List<Component> triggers() {
        provider.findAll(Component, By.expression('[id="' + id() + '"] [data-slot="navigation-menu-trigger"]'))
    }

    void open(String label) {
        Component trigger = triggers().find {
            provider.eval(it.id(), "it.textContent.replace(/\\s+/g, ' ').trim()") == label
        }
        if (trigger == null) {
            throw new ComponentException("NavigationMenu trigger '${label}' not found in Spartan NavigationMenu")
        }
        provider.click(trigger, [MouseModifiers.LEFT, MouseModifiers.SINGLE], [])
        Tyro.waitUntil {
            provider.findAll(Component, By.expression('[data-slot="navigation-menu-content"]')).any { it.visible() }
        }
    }

    Component link(String text) {
        List<Component> candidates = provider.findAll(Component, By.expression(
                '[id="' + id() + '"] [data-slot="navigation-menu-link"], [data-slot="navigation-menu-content"] [data-slot="navigation-menu-link"]'
        ))
        Component found = candidates.find {
            provider.eval(it.id(), "it.textContent.replace(/\\s+/g, ' ').trim()") == text
        }
        if (found == null) {
            throw new ComponentException("NavigationMenu link '${text}' not found in Spartan NavigationMenu")
        }
        found
    }
}
