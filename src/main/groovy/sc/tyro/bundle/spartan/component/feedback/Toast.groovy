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

import sc.tyro.core.By
import sc.tyro.core.ComponentException
import sc.tyro.core.Tyro
import sc.tyro.core.component.Component
import sc.tyro.core.input.MouseModifiers
import sc.tyro.core.support.property.TextSupport
import sc.tyro.core.support.property.TitleSupport
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Sonner Toast notification ({@code [data-sonner-toast]}).
 */
@CssIdentifier('[data-sonner-toast]')
class Toast extends Component implements TitleSupport, TextSupport {
    @Override
    String title() {
        provider.eval(id(), "it.querySelector('[data-title]')?.textContent?.replace(/\\s+/g, ' ')?.trim() || ''") ?: ''
    }

    @Override
    String text() {
        provider.eval(id(), "(it.querySelector('[data-description]') || it.querySelector('[data-title]') || it)?.textContent?.replace(/\\s+/g, ' ')?.trim() || ''") ?: ''
    }

    void dismiss() {
        Tyro.waitUntil {
            provider.check(id(), "Boolean(it && (!it.getAnimations || it.getAnimations().every(a => a.playState !== 'running')))")
        }
        List<Component> closeBtns = provider.findAll(Component, By.expression('[id="' + id() + '"] [data-close-button]'))
        if (closeBtns.empty) {
            throw new ComponentException('No [data-close-button] found on Spartan Toast; enable [closeButton]="true" on hlm-toaster')
        }
        Component closeBtn = closeBtns.first()
        provider.eval(closeBtn.id(), "it.scrollIntoView({ block: 'center', inline: 'center' })")
        provider.click(closeBtn, [MouseModifiers.LEFT, MouseModifiers.SINGLE], [])
    }
}
