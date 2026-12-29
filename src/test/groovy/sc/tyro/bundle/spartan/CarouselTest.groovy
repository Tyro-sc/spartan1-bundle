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
package sc.tyro.bundle.spartan

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import sc.tyro.bundle.spartan.component.data.Carousel

import static sc.tyro.bundle.spartan.SpartanDsl.*
import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class CarouselTest {
    @Test
    void 'navigate Spartan Carousel slides and verify bounds'() {
        visit "${BASE_URL}carousel"

        Carousel c = carousel('#demo-carousel')
        c.should { be visible }
        assert c.slides() == ['Slide 1', 'Slide 2', 'Slide 3']
        waitUntil { !c.canPrevious() && c.canNext() }

        c.next()
        waitUntil { c.canPrevious() && c.canNext() }

        c.next()
        waitUntil { c.canPrevious() && !c.canNext() }

        c.previous()
        waitUntil { c.canPrevious() && c.canNext() }
    }
}
