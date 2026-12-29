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

import sc.tyro.bundle.spartan.component.data.Autocomplete
import sc.tyro.bundle.spartan.component.data.Calendar
import sc.tyro.bundle.spartan.component.data.Carousel
import sc.tyro.bundle.spartan.component.data.Combobox
import sc.tyro.bundle.spartan.component.data.DatePicker
import sc.tyro.bundle.spartan.component.disclosure.Accordion
import sc.tyro.bundle.spartan.component.disclosure.Collapsible
import sc.tyro.bundle.spartan.component.disclosure.Tabs
import sc.tyro.bundle.spartan.component.feedback.Alert
import sc.tyro.bundle.spartan.component.feedback.Avatar
import sc.tyro.bundle.spartan.component.feedback.Badge
import sc.tyro.bundle.spartan.component.feedback.Card
import sc.tyro.bundle.spartan.component.feedback.Empty
import sc.tyro.bundle.spartan.component.feedback.Field
import sc.tyro.bundle.spartan.component.feedback.Spinner
import sc.tyro.bundle.spartan.component.feedback.Toast
import sc.tyro.bundle.spartan.component.form.InputOtp
import sc.tyro.bundle.spartan.component.form.RadioGroup
import sc.tyro.bundle.spartan.component.form.Toggle
import sc.tyro.bundle.spartan.component.form.ToggleGroup
import sc.tyro.bundle.spartan.component.navigation.Breadcrumb
import sc.tyro.bundle.spartan.component.navigation.Command
import sc.tyro.bundle.spartan.component.navigation.Menubar
import sc.tyro.bundle.spartan.component.navigation.NavigationMenu
import sc.tyro.bundle.spartan.component.navigation.Pagination
import sc.tyro.bundle.spartan.component.navigation.Sidebar
import sc.tyro.bundle.spartan.component.overlay.AlertDialog
import sc.tyro.bundle.spartan.component.overlay.ContextMenu
import sc.tyro.bundle.spartan.component.overlay.Dialog
import sc.tyro.bundle.spartan.component.overlay.Drawer
import sc.tyro.bundle.spartan.component.overlay.DropdownMenu
import sc.tyro.bundle.spartan.component.overlay.HoverCard
import sc.tyro.bundle.spartan.component.overlay.Popover
import sc.tyro.bundle.spartan.component.overlay.Sheet
import sc.tyro.bundle.spartan.component.overlay.Tooltip
import sc.tyro.core.Tyro
import sc.tyro.core.component.Component

/**
 * Static DSL facade for Spartan UI component factories, actions, and matchers.
 * Intended for static import alongside {@code sc.tyro.core.Tyro.*}.
 */
class SpartanDsl {
    static RadioGroup radioGroup(String selector) {
        Tyro.$(selector) as RadioGroup
    }

    static Toggle toggle(String text, Component parent = null) {
        Tyro.findByText(text, Toggle, parent)
    }

    static ToggleGroup toggleGroup(String selector) {
        Tyro.$(selector) as ToggleGroup
    }

    static InputOtp inputOtp(String selector) {
        Tyro.$(selector) as InputOtp
    }

    static Accordion accordion(String selector) {
        Tyro.$(selector) as Accordion
    }

    static Collapsible collapsible(String selector) {
        Tyro.$(selector) as Collapsible
    }

    static Tabs tabs(String selector) {
        Tyro.$(selector) as Tabs
    }

    static Dialog dialog() {
        Tyro.$('[data-slot="dialog-content"]') as Dialog
    }

    static void close(Dialog dialog) {
        dialog.close()
    }

    static AlertDialog alertDialog() {
        Tyro.$('[data-slot="alert-dialog-content"]') as AlertDialog
    }

    static Sheet sheet() {
        Tyro.$('[data-slot="sheet-content"]') as Sheet
    }

    static void close(Sheet sheet) {
        sheet.close()
    }

    static Drawer drawer() {
        Tyro.$('[data-slot="drawer-content"]') as Drawer
    }

    static void close(Drawer drawer) {
        drawer.close()
    }

    static Popover popover() {
        Tyro.$('[data-slot="popover-content"]') as Popover
    }

    static HoverCard hoverCard() {
        Tyro.$('[data-slot="hover-card-content"]') as HoverCard
    }

    static Tooltip tooltip() {
        Tyro.$('[data-slot="tooltip-content"], [role="tooltip"]') as Tooltip
    }

    static DropdownMenu dropdownMenu() {
        Tyro.$('[data-slot="dropdown-menu"]') as DropdownMenu
    }

    static ContextMenu contextMenu() {
        Tyro.$('[data-slot="dropdown-menu"]') as ContextMenu
    }

    static Menubar menubar(String selector) {
        Tyro.$(selector) as Menubar
    }

    static NavigationMenu navigationMenu(String selector) {
        Tyro.$(selector) as NavigationMenu
    }

    static Command command(String selector) {
        Tyro.$(selector) as Command
    }

    static Alert alert(String selector) {
        Tyro.$(selector) as Alert
    }

    static Badge badge(String selector) {
        Tyro.$(selector) as Badge
    }

    static Spinner spinner(String selector) {
        Tyro.$(selector) as Spinner
    }

    static Empty emptyState(String selector) {
        Tyro.$(selector) as Empty
    }

    static Card card(String selector) {
        Tyro.$(selector) as Card
    }

    static Avatar avatar(String selector) {
        Tyro.$(selector) as Avatar
    }

    static Field formField(String selector) {
        Tyro.$(selector) as Field
    }

    static Toast toast() {
        Tyro.$('[data-sonner-toast]') as Toast
    }

    static List<Toast> toasts() {
        Tyro.findAll(Toast)
    }

    static void dismiss(Toast toast) {
        toast.dismiss()
    }

    static Breadcrumb breadcrumb(String selector) {
        Tyro.$(selector) as Breadcrumb
    }

    static Pagination pagination(String selector) {
        Tyro.$(selector) as Pagination
    }

    static Sidebar sidebar(String selector) {
        Tyro.$(selector) as Sidebar
    }

    static Carousel carousel(String selector) {
        Tyro.$(selector) as Carousel
    }

    static Autocomplete autocomplete(String selector) {
        Tyro.$(selector) as Autocomplete
    }

    static Combobox combobox(String selector) {
        Tyro.$(selector) as Combobox
    }

    static Calendar calendar(String selector) {
        Tyro.$(selector) as Calendar
    }

    static DatePicker datePicker(String selector) {
        Tyro.$(selector) as DatePicker
    }
}
