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
package sc.tyro.bundle.spartan.component.data

import sc.tyro.core.By
import sc.tyro.core.component.Component
import sc.tyro.core.input.MouseModifiers
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Carousel ({@code hlm-carousel}).
 */
@CssIdentifier('[data-slot="carousel"]')
class Carousel extends Component {
    List<String> slides() {
        provider.findAll(Component, By.expression('[id="' + id() + '"] [data-slot="carousel-item"]'))
                .collect { provider.eval(it.id(), "it.textContent.replace(/\\s+/g, ' ').trim()") ?: '' }
    }

    boolean canNext() {
        provider.check(id(), "Boolean(it.querySelector('[data-slot=\"carousel-next\"]:not(:disabled):not([aria-disabled=\"true\"])'))")
    }

    boolean canPrevious() {
        provider.check(id(), "Boolean(it.querySelector('[data-slot=\"carousel-previous\"]:not(:disabled):not([aria-disabled=\"true\"])'))")
    }

    void next() {
        Component btn = provider.find(Component, By.expression('[id="' + id() + '"] [data-slot="carousel-next"]'))
        provider.click(btn, [MouseModifiers.LEFT, MouseModifiers.SINGLE], [])
    }

    void previous() {
        Component btn = provider.find(Component, By.expression('[id="' + id() + '"] [data-slot="carousel-previous"]'))
        provider.click(btn, [MouseModifiers.LEFT, MouseModifiers.SINGLE], [])
    }
}
