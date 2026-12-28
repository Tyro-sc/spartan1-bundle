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
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Radio ({@code hlm-radio}).
 */
@CssIdentifier('hlm-radio')
class Radio extends sc.tyro.core.component.Radio {
    @Override
    boolean checked() {
        provider.check(id(), "Boolean(it.querySelector('brn-radio')?.getAttribute('data-checked') === 'true' || it.querySelector('input[type=\"radio\"]')?.checked)")
    }

    @Override
    String label() {
        SpartanDom.resolveLabel(provider, id())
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
    boolean enabled() {
        !SpartanDom.isAriaOrDataDisabled(provider, id()) &&
                !provider.check(id(), "Boolean(it.querySelector('brn-radio[data-disabled=\"true\"], input[type=\"radio\"]:disabled'))")
    }

    String value() {
        provider.eval(id(), "it.querySelector('brn-radio')?.getAttribute('data-value') || it.querySelector('input[type=\"radio\"]')?.value || ''") ?: ''
    }
}
