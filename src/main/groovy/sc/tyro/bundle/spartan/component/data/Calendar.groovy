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
import sc.tyro.core.ComponentException
import sc.tyro.core.component.Component
import sc.tyro.core.input.MouseModifiers
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Calendar ({@code hlm-calendar}).
 */
@CssIdentifier('[data-slot="calendar"]')
class Calendar extends Component {
    String monthLabel() {
        provider.eval(id(), "it.querySelector('[brnCalendarHeader]')?.textContent?.replace(/\\s+/g, ' ')?.trim() || ''") ?: ''
    }

    Integer selectedDay() {
        String raw = provider.eval(id(), """(() => {
            const btn = it.querySelector('button[brnCalendarCellButton][aria-selected="true"], button[brnCalendarCellButton][data-selected-single="true"], button[brnCalendarCellButton][data-selected="true"]');
            return btn ? btn.textContent.trim() : '';
        })()""")
        raw ? Integer.valueOf(raw) : null
    }

    void selectDay(int day) {
        String target = String.valueOf(day)
        Component btn = provider.findAll(Component, By.expression('[id="' + id() + '"] button[brnCalendarCellButton]:not([data-outside="true"]):not([data-outside=""])')).find {
            provider.eval(it.id(), "it.textContent.trim()") == target
        }
        if (btn == null) {
            throw new ComponentException("Day '${day}' not found in Spartan Calendar")
        }
        provider.click(btn, [MouseModifiers.LEFT, MouseModifiers.SINGLE], [])
    }

    void nextMonth() {
        Component btn = provider.find(Component, By.expression('[id="' + id() + '"] [brnCalendarNextButton]'))
        provider.click(btn, [MouseModifiers.LEFT, MouseModifiers.SINGLE], [])
    }

    void previousMonth() {
        Component btn = provider.find(Component, By.expression('[id="' + id() + '"] [brnCalendarPreviousButton]'))
        provider.click(btn, [MouseModifiers.LEFT, MouseModifiers.SINGLE], [])
    }
}
