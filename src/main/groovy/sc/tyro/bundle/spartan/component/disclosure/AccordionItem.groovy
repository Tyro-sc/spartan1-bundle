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
package sc.tyro.bundle.spartan.component.disclosure

import sc.tyro.bundle.spartan.internal.SpartanDom
import sc.tyro.core.By
import sc.tyro.core.component.Component
import sc.tyro.core.input.MouseModifiers
import sc.tyro.core.support.property.TextSupport
import sc.tyro.core.support.property.TitleSupport
import sc.tyro.core.support.state.CollapseSupport
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Accordion Item ({@code [hlmAccordionItem]}).
 */
@CssIdentifier('[data-slot="accordion-item"]')
class AccordionItem extends Component implements CollapseSupport, TitleSupport, TextSupport {
    @Override
    boolean collapsed() {
        !expanded()
    }

    @Override
    boolean expanded() {
        provider.check(id(), "it.getAttribute('data-state') === 'open' || it.querySelector('[data-slot=\"accordion-trigger\"]')?.getAttribute('aria-expanded') === 'true'")
    }

    @Override
    String title() {
        provider.eval(id(), "it.querySelector('[data-slot=\"accordion-trigger\"]')?.textContent?.replace(/\\s+/g, ' ')?.trim() || ''") ?: ''
    }

    @Override
    String text() {
        provider.eval(id(), "it.querySelector('[data-slot=\"accordion-content\"]')?.textContent?.replace(/\\s+/g, ' ')?.trim() || ''") ?: ''
    }

    @Override
    boolean enabled() {
        !SpartanDom.isAriaOrDataDisabled(provider, id()) &&
                !provider.check(id(), "Boolean(it.querySelector('[data-slot=\"accordion-trigger\"]:is(:disabled, [aria-disabled=\"true\"], [data-disabled=\"\"], [data-disabled=\"true\"])'))")
    }

    void toggle() {
        Component trigger = provider.find(Component, By.expression('[id="' + id() + '"] [data-slot="accordion-trigger"]'))
        provider.click(trigger, [MouseModifiers.LEFT, MouseModifiers.SINGLE], [])
    }

    void expand() {
        if (collapsed()) {
            toggle()
        }
    }

    void collapse() {
        if (expanded()) {
            toggle()
        }
    }
}
