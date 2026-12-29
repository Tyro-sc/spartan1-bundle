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

import sc.tyro.core.component.Component
import sc.tyro.core.support.property.LabelSupport
import sc.tyro.core.support.property.TextSupport
import sc.tyro.core.support.state.ValiditySupport
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Field wrapper ({@code [hlmField]} / {@code hlm-field}).
 */
@CssIdentifier('[data-slot="field"]')
class Field extends Component implements LabelSupport, TextSupport, ValiditySupport {
    @Override
    String label() {
        provider.eval(id(), "it.querySelector('[data-slot=\"field-label\"]')?.textContent?.replace(/\\s+/g, ' ')?.trim() || ''") ?: ''
    }

    @Override
    String text() {
        provider.eval(id(), "it.querySelector('[data-slot=\"field-description\"]')?.textContent?.replace(/\\s+/g, ' ')?.trim() || ''") ?: ''
    }

    @Override
    String errorMessage() {
        provider.eval(id(), "it.querySelector('[data-slot=\"field-error\"]:not([hidden])')?.textContent?.replace(/\\s+/g, ' ')?.trim() || ''") ?: ''
    }

    @Override
    boolean valid() {
        !provider.check(id(), """(() => {
            if (!it) return false;
            if (it.getAttribute('data-invalid') === 'true' || it.getAttribute('aria-invalid') === 'true' || it.getAttribute('data-matches-spartan-invalid') === 'true') return true;
            if (it.querySelector('[aria-invalid="true"], [data-invalid="true"], [data-matches-spartan-invalid="true"]')) return true;
            const err = it.querySelector('[data-slot="field-error"]:not([hidden])');
            return Boolean(err && err.textContent.trim().length > 0);
        })()""")
    }
}
