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
package sc.tyro.bundle.spartan.component.overlay

import sc.tyro.core.By
import sc.tyro.core.Tyro
import sc.tyro.core.component.Component
import sc.tyro.core.input.Key
import sc.tyro.core.input.MouseModifiers
import sc.tyro.core.support.property.TextSupport
import sc.tyro.core.support.property.TitleSupport
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Drawer overlay content ({@code hlm-drawer-content}).
 */
@CssIdentifier('[data-slot="drawer-content"]')
class Drawer extends Component implements TitleSupport, TextSupport {
    @Override
    String title() {
        provider.eval(id(), "it.querySelector('[data-slot=\"drawer-title\"]')?.textContent?.replace(/\\s+/g, ' ')?.trim() || ''") ?: ''
    }

    @Override
    String text() {
        provider.eval(id(), "(it.querySelector('[data-slot=\"drawer-description\"]') || it)?.textContent?.replace(/\\s+/g, ' ')?.trim() || ''") ?: ''
    }

    void close() {
        if (provider.check(id(), "Boolean(it.querySelector('[data-slot=\"drawer-close\"], [hlmDrawerClose]'))")) {
            Component closeBtn = provider.find(Component, By.expression('[id="' + id() + '"] :is([data-slot="drawer-close"], [hlmDrawerClose])'))
            Tyro.waitUntil {
                provider.check(closeBtn.id(), '(() => { if (!it) return false; const r = it.getBoundingClientRect(); return r.width > 0 && r.height > 0 && r.top >= 0 && r.left >= 0 && r.right <= window.innerWidth && r.bottom <= window.innerHeight; })()')
            }
            provider.click(closeBtn, [MouseModifiers.LEFT, MouseModifiers.SINGLE], [])
        } else {
            provider.type([Key.ESCAPE])
        }
    }
}
