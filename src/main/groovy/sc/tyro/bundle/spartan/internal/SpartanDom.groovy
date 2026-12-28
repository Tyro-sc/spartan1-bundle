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

import sc.tyro.core.Provider

/**
 * Shared JavaScript DOM helpers for querying Spartan UI Brain/Helm ARIA and data-attribute contracts.
 */
class SpartanDom {
    static String resolveLabel(Provider provider, String id) {
        provider.eval(id, """(() => {
            if (!it) return '';
            const candidates = [it, ...it.querySelectorAll('brn-radio, brn-checkbox, brn-switch, input[type="radio"]')];
            for (const el of candidates) {
                const ariaLabel = el.getAttribute('aria-label');
                if (ariaLabel && ariaLabel.trim()) return ariaLabel.trim();
                const labelledBy = el.getAttribute('aria-labelledby');
                if (labelledBy) {
                    const text = labelledBy.trim().split(/\\s+/)
                        .map(ref => document.getElementById(ref)?.textContent?.trim() || '')
                        .filter(Boolean).join(' ').trim();
                    if (text) return text;
                }
            }
            const findLabelFor = (el) => {
                if (!el) return null;
                const elId = el.getAttribute('id');
                if (!elId) return null;
                return document.querySelector('label[for="' + CSS.escape(elId) + '"]');
            };
            for (const el of candidates) {
                const directLabel = findLabelFor(el);
                if (directLabel) return directLabel.textContent.trim();
            }
            let ancestor = it.parentElement;
            while (ancestor && ancestor !== document.body) {
                const tag = ancestor.tagName.toLowerCase();
                if (tag.startsWith('brn-') || tag.startsWith('hlm-')) {
                    const ancestorLabel = findLabelFor(ancestor);
                    if (ancestorLabel) return ancestorLabel.textContent.trim();
                }
                ancestor = ancestor.parentElement;
            }
            const wrapping = it.closest('label');
            if (wrapping) {
                const clone = wrapping.cloneNode(true);
                clone.querySelectorAll('button, input, select, textarea, hlm-checkbox, hlm-switch, hlm-radio, hlm-select, hlm-select-multiple, hlm-slider').forEach(n => n.remove());
                return clone.textContent.replace(/\\s+/g, ' ').trim();
            }
            return '';
        })()""") ?: ''
    }

    static String resolveDescribedBy(Provider provider, String id) {
        provider.eval(id, """(() => {
            if (!it) return '';
            const candidates = [it, ...it.querySelectorAll('brn-radio, brn-checkbox, brn-switch, input[type="radio"]')];
            let describedBy = '';
            for (const el of candidates) {
                const attr = el.getAttribute('aria-describedby');
                if (attr && attr.trim()) { describedBy = attr; break; }
            }
            if (!describedBy) {
                describedBy = it.closest('brn-checkbox, brn-switch, brn-radio, brn-select, hlm-checkbox, hlm-switch, hlm-radio, hlm-select, hlm-select-multiple')?.getAttribute('aria-describedby') || '';
            }
            if (!describedBy) return '';
            return describedBy.trim().split(/\\s+/)
                .map(ref => document.getElementById(ref)?.textContent?.trim() || '')
                .filter(Boolean).join(' ').trim();
        })()""") ?: ''
    }

    static boolean isAriaOrDataDisabled(Provider provider, String id) {
        provider.check(id, """(() => {
            if (!it) return false;
            if (it.matches(':disabled') || it.hasAttribute('disabled') || it.getAttribute('aria-disabled') === 'true') return true;
            if (it.getAttribute('data-disabled') === '' || it.getAttribute('data-disabled') === 'true') return true;
            const host = it.closest('hlm-checkbox, hlm-switch, hlm-radio, hlm-select, hlm-select-multiple, hlm-slider, hlm-toggle-group, hlm-input-otp');
            if (host && (host.getAttribute('data-disabled') === '' || host.getAttribute('data-disabled') === 'true' || host.getAttribute('aria-disabled') === 'true')) return true;
            return false;
        })()""")
    }

    static boolean isValid(Provider provider, String id) {
        !provider.check(id, """(() => {
            if (!it) return false;
            const isElInvalid = (el) => Boolean(el && (
                el.getAttribute('aria-invalid') === 'true'
                || el.getAttribute('data-invalid') === 'true'
                || el.getAttribute('data-matches-spartan-invalid') === 'true'
            ));
            if (isElInvalid(it)) return true;
            for (const child of it.querySelectorAll('brn-radio, brn-checkbox, brn-switch, input[type="radio"]')) {
                if (isElInvalid(child)) return true;
            }
            const host = it.closest('brn-checkbox, brn-switch, brn-radio, brn-select, hlm-checkbox, hlm-switch, hlm-radio, hlm-select, hlm-select-multiple');
            return isElInvalid(host);
        })()""")
    }
}
