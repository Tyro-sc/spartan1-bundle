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
import sc.tyro.core.ComponentException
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
        BigDecimal min = minimum() as BigDecimal
        BigDecimal max = maximum() as BigDecimal
        provider.eval(id(), "it.querySelector('[role=\"slider\"]')?.focus()")

        if (min != null && desired <= min) {
            dispatchKey('Home')
            return
        }
        if (max != null && desired >= max) {
            dispatchKey('End')
            return
        }

        BigDecimal current = value() as BigDecimal
        if (current == null || current == desired) {
            return
        }

        // Probe one single step to discover the actual step increment
        String probeKey = current < desired ? 'ArrowRight' : 'ArrowLeft'
        dispatchKey(probeKey)
        BigDecimal next = value() as BigDecimal
        if (next == null || next == current) {
            throw new ComponentException("Unable to change Slider value from ${current} to ${desired}")
        }
        BigDecimal stepSize = (next - current).abs()
        BigDecimal pageStep = stepSize * 10
        current = next

        int maxIterations = (int) Math.ceil(((desired - current).abs() / stepSize).doubleValue()) + 20
        for (int i = 0; i < maxIterations; i++) {
            if (current == desired) {
                return
            }
            BigDecimal remaining = (desired - current).abs()
            boolean movingUp = current < desired
            String key
            if (remaining >= pageStep) {
                key = movingUp ? 'PageUp' : 'PageDown'
            } else {
                key = movingUp ? 'ArrowRight' : 'ArrowLeft'
            }
            dispatchKey(key)
            BigDecimal updated = value() as BigDecimal
            if (updated == null || updated == current) {
                break
            }
            if ((movingUp && updated > desired) || (!movingUp && updated < desired)) {
                return
            }
            current = updated
        }

        if (current != desired) {
            throw new ComponentException("Slider did not reach target value ${desired}; stopped at ${current}")
        }
    }

    private void dispatchKey(String key) {
        provider.eval(id(), "it.querySelector('[role=\"slider\"]')?.dispatchEvent(new KeyboardEvent('keydown', { key: '${key}', bubbles: true, cancelable: true }))")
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
