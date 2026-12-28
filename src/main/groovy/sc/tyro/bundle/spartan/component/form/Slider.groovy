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
import sc.tyro.core.component.field.RangeField
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Slider ({@code hlm-slider}).
 */
@CssIdentifier('hlm-slider')
class Slider extends RangeField {
    @Override
    Number value() {
        String raw = provider.eval(id(), "it.querySelector('[role=\"slider\"]')?.getAttribute('aria-valuenow')")
        raw?.trim() ? (raw.trim() as BigDecimal) : null
    }

    @Override
    void value(Object target) {
        if (target == null || !enabled()) {
            return
        }
        BigDecimal desired = target as BigDecimal
        provider.eval(id(), "it.querySelector('[role=\"slider\"]')?.focus()")
        BigDecimal current = value() as BigDecimal
        for (int i = 0; i < 500; i++) {
            if (current == null || current == desired) {
                break
            }
            String key = current < desired ? 'ArrowRight' : 'ArrowLeft'
            provider.eval(id(), "it.querySelector('[role=\"slider\"]')?.dispatchEvent(new KeyboardEvent('keydown', { key: '${key}', bubbles: true, cancelable: true }))")
            BigDecimal next = value() as BigDecimal
            if (next == null || next == current) {
                break
            }
            if ((current < desired && next > desired) || (current > desired && next < desired)) {
                break
            }
            current = next
        }
    }

    @Override
    Number minimum() {
        String raw = provider.eval(id(), "it.querySelector('[role=\"slider\"]')?.getAttribute('aria-valuemin')")
        raw?.trim() ? (raw.trim() as BigDecimal) : null
    }

    @Override
    Number maximum() {
        String raw = provider.eval(id(), "it.querySelector('[role=\"slider\"]')?.getAttribute('aria-valuemax')")
        raw?.trim() ? (raw.trim() as BigDecimal) : null
    }

    @Override
    Number step() {
        String raw = provider.eval(id(), "it.getAttribute('step') || it.getAttribute('data-step')")
        raw?.trim() ? (raw.trim() as BigDecimal) : 0
    }

    @Override
    boolean inRange() {
        Number v = value()
        Number min = minimum()
        Number max = maximum()
        v != null && (min == null || v >= min) && (max == null || v <= max)
    }

    @Override
    String label() {
        String own = SpartanDom.resolveLabel(provider, id())
        if (own) {
            return own
        }
        provider.eval(id(), "it.querySelector('[role=\"slider\"]')?.getAttribute('aria-label')?.trim() || ''") ?: ''
    }

    @Override
    String placeholder() {
        ''
    }

    @Override
    boolean valid() {
        SpartanDom.isValid(provider, id())
    }

    @Override
    String errorMessage() {
        SpartanDom.resolveDescribedBy(provider, id())
    }

    @Override
    boolean focused() {
        provider.check(id(), "Boolean(it && (document.activeElement === it || it.contains(document.activeElement)))")
    }

    @Override
    void clear() {
        Number min = minimum()
        if (min != null) {
            value(min)
        }
    }

    @Override
    boolean empty() {
        value() == null
    }

    @Override
    boolean readOnly() {
        provider.check(id(), "it.getAttribute('aria-readonly') === 'true' || it.querySelector('[role=\"slider\"]')?.getAttribute('aria-readonly') === 'true'")
    }

    @Override
    boolean required() {
        provider.check(id(), "it.getAttribute('aria-required') === 'true' || it.querySelector('[role=\"slider\"]')?.getAttribute('aria-required') === 'true'")
    }

    @Override
    boolean enabled() {
        !SpartanDom.isAriaOrDataDisabled(provider, id())
    }
}
