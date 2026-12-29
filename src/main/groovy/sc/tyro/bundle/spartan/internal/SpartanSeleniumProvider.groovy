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
package sc.tyro.bundle.spartan.internal

import org.openqa.selenium.WebDriver
import sc.tyro.core.component.Component
import sc.tyro.web.SeleniumProvider

/**
 * SeleniumProvider specialization that prevents internal native HTML5 elements
 * rendered inside Spartan Helm hosts (e.g. {@code <input type="radio">} inside {@code hlm-radio})
 * from causing duplicate matches when querying core semantic types.
 */
class SpartanSeleniumProvider extends SeleniumProvider {
    SpartanSeleniumProvider(WebDriver webDriver) {
        super(webDriver)
    }

    @Override
    boolean visible(Component component) {
        check(component.id(), 'Boolean(it && (it.offsetWidth || it.offsetHeight || it.getClientRects().length))')
    }

    @Override
    <T extends Component> List<T> findAll(Class<T> clazz) {
        deduplicateMatches(super.findAll(clazz), clazz)
    }

    @Override
    <T extends Component> List<T> findAll(Class<T> clazz, Component parent) {
        deduplicateMatches(super.findAll(clazz, parent), clazz)
    }

    private <T extends Component> List<T> deduplicateMatches(List<T> components, Class<T> requestedType) {
        List<T> spartanMatches = components.findAll { it.class.name.startsWith('sc.tyro.bundle.spartan.') }
        List<T> filtered = spartanMatches.empty ? components : components.findAll { T c ->
            if (!c.class.name.startsWith('sc.tyro.bundle.html5.')) {
                return true
            }
            !spartanMatches.any { T spartan -> spartan.id() == c.id() || contains(spartan, c) }
        }
        Map<String, T> byId = new LinkedHashMap<>()
        for (T c : filtered) {
            String cid = c.id()
            T existing = byId.get(cid)
            if (existing == null || (c.class == requestedType && existing.class != requestedType)) {
                byId.put(cid, c)
            }
        }
        new ArrayList<T>(byId.values())
    }
}
