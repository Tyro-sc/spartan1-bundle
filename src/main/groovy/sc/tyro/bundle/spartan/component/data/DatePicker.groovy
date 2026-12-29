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

import sc.tyro.core.By
import sc.tyro.core.Tyro
import sc.tyro.core.component.Component
import sc.tyro.core.input.MouseModifiers
import sc.tyro.core.support.property.ValueSupport
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Date Picker ({@code hlm-date-picker}).
 */
@CssIdentifier('hlm-date-picker, [data-slot="date-picker"]')
class DatePicker extends Component implements ValueSupport {
    @Override
    Object value() {
        provider.eval(id(), "it.querySelector('[data-slot=\"date-picker-trigger\"] button, button')?.textContent?.replace(/\\s+/g, ' ')?.trim() || ''") ?: ''
    }

    Calendar open() {
        Component trigger = provider.find(Component, By.expression('[id="' + id() + '"] :is([data-slot="date-picker-trigger"] button, button)'))
        provider.click(trigger, [MouseModifiers.LEFT, MouseModifiers.SINGLE], [])
        Tyro.waitUntil {
            provider.findAll(Calendar, By.expression('[data-slot="popover-content"] [data-slot="calendar"]')).any { it.visible() }
        }
        provider.find(Calendar, By.expression('[data-slot="popover-content"] [data-slot="calendar"]'))
    }
}
