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
    private static final String SPARTAN_WRAPPED_HOSTS =
            'hlm-checkbox, hlm-switch, hlm-radio, hlm-select, hlm-select-multiple, hlm-slider, hlm-input-otp'

    SpartanSeleniumProvider(WebDriver webDriver) {
        super(webDriver)
    }

    @Override
    <T extends Component> List<T> findAll(Class<T> clazz) {
        filterWrappedHtml5(super.findAll(clazz))
    }

    @Override
    <T extends Component> List<T> findAll(Class<T> clazz, Component parent) {
        filterWrappedHtml5(super.findAll(clazz, parent))
    }

    private <T extends Component> List<T> filterWrappedHtml5(List<T> components) {
        components.findAll { T c ->
            if (!c.class.name.startsWith('sc.tyro.bundle.html5.')) {
                return true
            }
            !check(c.id(), "Boolean(it && it.closest('${SPARTAN_WRAPPED_HOSTS}'))")
        }
    }
}
