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

import groovy.json.JsonOutput
import sc.tyro.bundle.spartan.internal.SpartanDom
import sc.tyro.core.component.Component
import sc.tyro.core.support.Clearable
import sc.tyro.core.support.property.LengthSupport
import sc.tyro.core.support.property.ValueSupport
import sc.tyro.core.support.state.EmptySupport
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Input OTP ({@code hlm-input-otp}).
 */
@CssIdentifier('hlm-input-otp')
class InputOtp extends Component implements ValueSupport, LengthSupport, Clearable, EmptySupport {
    @Override
    Object value() {
        provider.eval(id(), "it.querySelector('input')?.value ?? ''") ?: ''
    }

    void value(Object value) {
        if (!enabled()) {
            return
        }
        String str = value != null ? String.valueOf(value) : ''
        provider.eval(id(), """(() => {
            const input = it.querySelector('input');
            if (!input || input.disabled) return;
            input.focus();
            input.value = ${JsonOutput.toJson(str)};
            input.dispatchEvent(new Event('input', { bubbles: true }));
            input.dispatchEvent(new Event('change', { bubbles: true }));
        })()""")
    }

    @Override
    Integer length() {
        String raw = provider.eval(id(), """(() => {
            const input = it.querySelector('input');
            const max = input?.getAttribute('maxlength');
            if (max && Number(max) > 0) return String(Number(max));
            return String(it.querySelectorAll('[data-slot="input-otp-slot"]').length);
        })()""")
        raw ? Integer.valueOf(raw) : 0
    }

    @Override
    void clear() {
        value('')
    }

    @Override
    boolean empty() {
        String current = value() as String
        current == null || current.isEmpty()
    }

    @Override
    boolean enabled() {
        !provider.check(id(), "Boolean(it.querySelector('input')?.disabled)") &&
                !SpartanDom.isAriaOrDataDisabled(provider, id())
    }
}
