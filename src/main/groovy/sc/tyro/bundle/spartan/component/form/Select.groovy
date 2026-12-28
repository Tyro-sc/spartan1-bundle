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
import sc.tyro.core.By
import sc.tyro.core.ComponentException
import sc.tyro.core.component.Dropdown
import sc.tyro.core.component.Group
import sc.tyro.core.component.Item
import sc.tyro.core.input.MouseModifiers
import sc.tyro.core.support.UnSelectable
import sc.tyro.web.CssIdentifier

/**
 * Spartan UI Helm Select ({@code hlm-select} and {@code hlm-select-multiple}).
 * Anchors on the visible trigger button and resolves options/groups inside the linked Angular CDK overlay.
 */
@CssIdentifier('[data-slot="select"] button[data-slot="select-trigger"]')
class Select extends Dropdown implements UnSelectable {
    @Override
    String label() {
        SpartanDom.resolveLabel(provider, id())
    }

    @Override
    boolean empty() {
        provider.check(id(), "it.hasAttribute('data-placeholder')")
    }

    @Override
    boolean valid() {
        SpartanDom.isValid(provider, id())
    }

    @Override
    String errorMessage() {
        SpartanDom.resolveDescribedBy(provider, id())
    }

    @Override
    boolean enabled() {
        !SpartanDom.isAriaOrDataDisabled(provider, id())
    }

    @Override
    List<Item> items() {
        String listId = openOverlayListId()
        if (!listId) {
            return Collections.emptyList()
        }
        provider.findAll(SelectOption, By.expression('[id="' + listId + '"] hlm-select-item')) as List<Item>
    }

    @Override
    Item item(String value) {
        Item found = items().find { it.value() == value }
        if (found == null) {
            throw new ComponentException("Option '${value}' not found in Spartan Select '${label()}'")
        }
        found
    }

    @Override
    List<Group> groups() {
        String listId = openOverlayListId()
        if (!listId) {
            return Collections.emptyList()
        }
        provider.findAll(SelectGroup, By.expression('[id="' + listId + '"] [data-slot="select-group"]')) as List<Group>
    }

    @Override
    Group group(String value) {
        Group found = groups().find { it.value() == value }
        if (found == null) {
            throw new ComponentException("Group '${value}' not found in Spartan Select '${label()}'")
        }
        found
    }

    private String openOverlayListId() {
        if (!enabled()) {
            return ''
        }
        String listId = provider.eval(id(), "it.getAttribute('aria-expanded') === 'true' ? (it.getAttribute('aria-controls') || '') : ''")
        if (listId) {
            return listId
        }
        // Close any other open Spartan select overlay so CDK backdrop does not intercept the trigger click
        provider.eval(id(), """(() => {
            document.querySelectorAll('button[data-slot="select-trigger"][aria-expanded="true"]').forEach(btn => {
                if (btn !== it) btn.click();
            });
            return '';
        })()""")
        provider.click(this, [MouseModifiers.LEFT, MouseModifiers.SINGLE], [])
        long deadline = System.currentTimeMillis() + 2000L
        while (System.currentTimeMillis() < deadline) {
            listId = provider.eval(id(), "it.getAttribute('aria-expanded') === 'true' ? (it.getAttribute('aria-controls') || '') : ''")
            if (listId) {
                return listId
            }
            Thread.sleep(50L)
        }
        ''
    }
}
