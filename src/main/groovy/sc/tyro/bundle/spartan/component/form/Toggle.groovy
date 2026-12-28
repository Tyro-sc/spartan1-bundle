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
import sc.tyro.core.component.Component
import sc.tyro.core.support.Switchable
import sc.tyro.core.support.UnSwitchable
import sc.tyro.core.support.property.TextSupport
import sc.tyro.core.support.state.SwitchSupport
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Toggle ({@code button[hlmToggle]}).
 */
@CssIdentifier('[data-slot="toggle"]')
class Toggle extends Component implements TextSupport, SwitchSupport, Switchable, UnSwitchable {
    @Override
    String text() {
        provider.eval(id(), "it.textContent.trim()") ?: ''
    }

    @Override
    boolean on() {
        provider.check(id(), "it.getAttribute('data-state') === 'on' || it.getAttribute('aria-pressed') === 'true'")
    }

    @Override
    boolean enabled() {
        !SpartanDom.isAriaOrDataDisabled(provider, id())
    }
}
