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
        provider.eval(id(), """(() => {
            const btn = it.querySelector('[data-slot="date-picker-trigger"] button, button');
            if (!btn || btn.hasAttribute('data-placeholder')) return '';
            return btn.textContent.replace(/\\s+/g, ' ').trim();
        })()""") ?: ''
    }

    Calendar open() {
        Component trigger = provider.find(Component, By.expression('[id="' + id() + '"] :is([data-slot="date-picker-trigger"] button, button)'))
        if (!provider.check(trigger.id(), "it.getAttribute('aria-expanded') === 'true'")) {
            provider.click(trigger, [MouseModifiers.LEFT, MouseModifiers.SINGLE], [])
        }
        String calendarSelector = resolveCalendarSelector(trigger)
        Tyro.waitUntil {
            provider.findAll(Calendar, By.expression(resolveCalendarSelector(trigger))).any { it.visible() }
        }
        calendarSelector = resolveCalendarSelector(trigger)
        provider.findAll(Calendar, By.expression(calendarSelector)).find { it.visible() }
    }

    private String resolveCalendarSelector(Component trigger) {
        String controlsId = provider.eval(trigger.id(), "it.getAttribute('aria-controls') || ''")
        controlsId
                ? '[id="' + controlsId.replace('\\', '\\\\').replace('"', '\\"') + '"] [data-slot="calendar"]'
                : '[data-slot="popover-content"][data-state="open"] [data-slot="calendar"]'
    }
}
