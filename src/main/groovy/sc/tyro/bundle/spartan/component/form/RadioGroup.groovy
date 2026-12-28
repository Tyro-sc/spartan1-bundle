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

import sc.tyro.core.By
import sc.tyro.core.component.Component
import sc.tyro.core.support.property.ValueSupport
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Radio Group ({@code hlm-radio-group}).
 */
@CssIdentifier('hlm-radio-group, [hlmRadioGroup]')
class RadioGroup extends Component implements ValueSupport {
    List<Radio> radios() {
        provider.findAll(Radio, By.expression('[id="' + id() + '"] hlm-radio'))
    }

    Radio selectedRadio() {
        radios().find { it.checked() }
    }

    @Override
    Object value() {
        provider.eval(id(), """(() => {
            const checked = it.querySelector('brn-radio[data-checked="true"]');
            if (checked) return checked.getAttribute('data-value') || '';
            const input = it.querySelector('input[type="radio"]:checked');
            return input ? input.value : '';
        })()""") ?: ''
    }
}
