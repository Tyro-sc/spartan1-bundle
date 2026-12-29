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
import sc.tyro.bundle.spartan.component.navigation.Menubar
import sc.tyro.bundle.spartan.component.navigation.NavigationMenu
import sc.tyro.bundle.spartan.component.overlay.ContextMenu
import sc.tyro.bundle.spartan.component.overlay.DropdownMenu

import static sc.tyro.bundle.spartan.SpartanDsl.*
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class MenuTest {
    @Test
    void 'open dropdown menu, verify disabled item, and select an item'() {
        visit "${SpartanTestExtension.BASE_URL}dropdown-menu"

        clickOn button('Open Menu')
        DropdownMenu menu = dropdownMenu()
        menu.should {
            be visible
            have items('Profile', 'Settings', 'Billing')
            have disabledItem('Billing')
        }
        assert findAll(DropdownMenu).size() == 1

        on menu select 'Settings'
        menu.should { be hidden }
        ($('#dropdown-action') as P).should { have text('Action: Settings') }
    }

    @Test
    void 'open context menu via right click and select an item'() {
        visit "${SpartanTestExtension.BASE_URL}context-menu"

        rightClickOn $('#context-zone')
        ContextMenu menu = contextMenu()
        menu.should {
            be visible
            have items('Copy', 'Paste', 'Delete')
            have disabledItem('Delete')
        }

        on menu select 'Copy'
        menu.should { be hidden }
        ($('#context-action') as P).should { have text('Action: Copy') }
    }

    @Test
    void 'open menubar menu and select an item'() {
        visit "${SpartanTestExtension.BASE_URL}menubar"

        Menubar bar = menubar('[data-testid="app-menubar"]')
        bar.should { be visible }

        DropdownMenu fileMenu = bar.open('File')
        fileMenu.should {
            be visible
            have items('New Tab', 'Print')
        }

        on fileMenu select 'Print'
        fileMenu.should { be hidden }
        ($('#menubar-action') as P).should { have text('Action: Print') }
    }

    @Test
    void 'interact with navigation menu trigger and links'() {
        visit "${SpartanTestExtension.BASE_URL}navigation-menu"

        NavigationMenu nav = navigationMenu('#main-nav')
        nav.should { be visible }

        nav.open('Getting Started')
        clickOn nav.link('Installation')
        ($('#nav-selected') as P).should { have text('Selected: Installation') }
    }
}
