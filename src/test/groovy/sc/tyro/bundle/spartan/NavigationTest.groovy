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
import sc.tyro.bundle.html5.P
import sc.tyro.bundle.spartan.component.navigation.Breadcrumb
import sc.tyro.bundle.spartan.component.navigation.Pagination
import sc.tyro.bundle.spartan.component.navigation.Sidebar

import static sc.tyro.bundle.spartan.SpartanDsl.*
import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class NavigationTest {
    @Test
    void 'read Spartan Breadcrumb trail and current page'() {
        visit "${BASE_URL}breadcrumb"

        Breadcrumb bc = breadcrumb('#page-breadcrumb')
        bc.should { be visible }
        assert bc.trail() == ['Home', 'Components', 'Breadcrumb']
        assert bc.current() == 'Breadcrumb'
    }

    @Test
    void 'navigate Spartan Pagination pages'() {
        visit "${BASE_URL}pagination"

        Pagination p = pagination('#items-pagination')
        p.should {
            be visible
            have value(1)
        }

        p.next()
        p.should { have value(2) }
        ($('#pagination-status') as P).should { have text('Page: 2') }

        p.page(3)
        p.should { have value(3) }
        ($('#pagination-status') as P).should { have text('Page: 3') }

        p.previous()
        p.should { have value(2) }
    }

    @Test
    void 'collapse and expand Spartan Sidebar'() {
        visit "${BASE_URL}sidebar"

        Sidebar sb = sidebar('#demo-sidebar')
        sb.should {
            be visible
            be expanded
        }

        sb.collapse()
        sb.should { be collapsed }

        sb.expand()
        sb.should { be expanded }
    }
}
