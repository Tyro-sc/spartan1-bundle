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
package sc.tyro.bundle.spartan.component.navigation

import sc.tyro.core.By
import sc.tyro.core.Tyro
import sc.tyro.core.component.Component
import sc.tyro.core.input.MouseModifiers
import sc.tyro.core.support.state.CollapseSupport
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Sidebar ({@code [hlmSidebarWrapper]} / {@code hlm-sidebar}).
 */
@CssIdentifier('[data-slot="sidebar-wrapper"]')
class Sidebar extends Component implements CollapseSupport {
    @Override
    boolean collapsed() {
        !expanded()
    }

    @Override
    boolean expanded() {
        provider.check(id(), """(() => {
            if (!it) return false;
            const target = it.getAttribute('data-state') ? it : it.querySelector('hlm-sidebar, [data-slot="sidebar"]');
            const state = target?.getAttribute('data-state');
            if (state) return state === 'expanded';
            const mobileSheet = document.querySelector('[data-slot="sidebar"][data-mobile="true"]');
            return Boolean(mobileSheet && mobileSheet.getAttribute('data-state') === 'open');
        })()""")
    }

    void toggle() {
        Tyro.waitUntil {
            provider.check(id(), """(() => {
                if (!it) return false;
                const els = [it, ...it.querySelectorAll('[data-slot="sidebar-gap"], [data-slot="sidebar-container"]')];
                return els.every(el => !el.getAnimations || el.getAnimations().every(a => a.playState !== 'running'));
            })()""")
        }
        Component trigger = provider.find(Component, By.expression('[id="' + id() + '"] [data-slot="sidebar-trigger"]'))
        provider.eval(trigger.id(), "it.scrollIntoView({ block: 'center', inline: 'center' })")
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
