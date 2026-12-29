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
package sc.tyro.bundle.spartan.component.feedback

import sc.tyro.bundle.spartan.internal.SpartanDom
import sc.tyro.core.component.ProgressBar
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Progress ({@code hlm-progress} or {@code [hlmProgress]}).
 */
@CssIdentifier('[data-slot="progress"]')
class Progress extends ProgressBar {
    @Override
    Object value() {
        String raw = provider.eval(id(), "it.getAttribute('aria-valuenow') ?? ''")
        parseNumber(raw)
    }

    @Override
    Object maximum() {
        String raw = provider.eval(id(), "it.getAttribute('aria-valuemax') ?? '100'")
        parseNumber(raw)
    }

    @Override
    String label() {
        SpartanDom.resolveLabel(provider, id())
    }

    private static Object parseNumber(String raw) {
        if (!raw) {
            return null
        }
        try {
            BigDecimal bd = new BigDecimal(raw.trim())
            return bd.stripTrailingZeros().scale() <= 0 ? bd.intValueExact() : bd.doubleValue()
        } catch (NumberFormatException | ArithmeticException ignored) {
            return raw.trim()
        }
    }
}
