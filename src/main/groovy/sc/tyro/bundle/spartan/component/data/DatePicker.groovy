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
    private static final String TRIGGER_SELECTOR =
            ':is([data-slot="date-picker-trigger"] button, hlm-date-picker-input [data-slot="input-group-addon"] button:last-of-type)'

    @Override
    Object value() {
        provider.eval(id(), """(() => {
            const input = it.querySelector('hlm-date-picker-input input, input');
            if (input) return (input.value || '').trim();
            const btn = it.querySelector('[data-slot="date-picker-trigger"] button, button');
            if (!btn || btn.hasAttribute('data-placeholder')) return '';
            return btn.textContent.replace(/\\s+/g, ' ').trim();
        })()""") ?: ''
    }

    Calendar open() {
        List<Component> triggers = provider.findAll(Component, By.expression('[id="' + id() + '"] ' + TRIGGER_SELECTOR))
        Component trigger = triggers.empty
                ? provider.find(Component, By.expression('[id="' + id() + '"] button'))
                : triggers.first()
        if (!provider.check(trigger.id(), "it.getAttribute('aria-expanded') === 'true'")) {
            provider.click(trigger, [MouseModifiers.LEFT, MouseModifiers.SINGLE], [])
        }
        Tyro.waitUntil {
            provider.findAll(Calendar, By.expression(resolveCalendarSelector(trigger))).any { it.visible() }
        }
        provider.findAll(Calendar, By.expression(resolveCalendarSelector(trigger))).find { it.visible() }
    }

    private String resolveCalendarSelector(Component trigger) {
        String controlsId = provider.eval(trigger.id(), "it.getAttribute('aria-controls') || ''")
        controlsId
                ? '[id="' + controlsId.replace('\\', '\\\\').replace('"', '\\"') + '"] [data-slot="calendar"]'
                : '[data-slot="popover-content"][data-state="open"] [data-slot="calendar"]'
    }
}
