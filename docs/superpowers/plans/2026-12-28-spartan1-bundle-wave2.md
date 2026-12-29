# Spartan UI Bundle (`spartan1-bundle`) — Wave 2 Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Implement Wave 2 of `sc.tyro:spartan1-bundle` — 15 Spartan Helm 1.x disclosure, overlay, menu, and command components (`Accordion`, `Collapsible`, `Tabs`, `Dialog`, `AlertDialog`, `Sheet`, `Drawer`, `Popover`, `HoverCard`, `Tooltip`, `DropdownMenu`, `ContextMenu`, `Menubar`, `NavigationMenu`, `Command`) with `SpartanDsl` factories/actions, Angular showcase pages, and Chrome/Firefox integration tests.

**Architecture:** Extends the Wave 1 single-module Maven + Angular 22 + Spartan UI 1.11.3 showcase architecture. Disclosure and tab components anchor on Spartan's `data-slot` / `hlm-*` elements and implement `tyro-core` support interfaces (`CollapseSupport`, `ItemSupport`, `Selectable`, `TitleSupport`, `TextSupport`). Overlay and menu components model the **active overlay content** portaled into `.cdk-overlay-container` (per Spec Section 5.2), opened via standard `Tyro.*` actions (`clickOn`, `rightClickOn`, `hoverOn`) and asserted/interacted with through `SpartanDsl`.

**Tech Stack:** Java 17, Groovy 6.0.2, `sc.tyro:tyro-web:1.8.0`, JUnit 6.1.3, Javalin 7.3.0, Selenium 4.55.0, WebDriverManager 6.1.0, Angular 22, Tailwind CSS v4, `@angular/cdk`, `@spartan-ng/brain` 1.11.3, `@spartan-ng/cli` 1.11.3.

**Spec:** [`docs/superpowers/specs/2026-12-28-spartan1-bundle-design.md`](../specs/2026-12-28-spartan1-bundle-design.md)

## Global Constraints

- Java 17 target (`maven.compiler.source=17`); Groovy `6.0.2`; do not modify `tyro-core` or `tyro-web`.
- Apache 2.0 license header (`Copyright © ${year} Ovea (d.avenante@gmail.com)`) required on all `.groovy` files; `./mvnw clean package license:check` (CodeNarc + JaCoCo + license check) must pass.
- Never use Tailwind utility classes in selectors or state checks; anchor on `data-slot`, `hlm-*`, `role`, and Brain's ARIA / `data-state` / `data-disabled` contracts.
- Every concrete component class must declare `@CssIdentifier('...')` directly on the class and have a public no-arg constructor.
- All Groovy tests must use explicit `assert`, `assertThat`, or `should { ... }` assertions.
- Work on a feature branch off `main` (`feat/wave2-spartan-bundle`) using Conventional Commits.

## Review Focus

1. **CDK overlay dismissal & Escape / close button handling (`Dialog`, `AlertDialog`, `Sheet`, `Drawer`, `Popover`):** Closing an overlay must transition it to hidden/removed cleanly so `should { be hidden }` or `should { be absent }` passes without flakiness from CSS exit animations — verified in Tasks 3, 4, and 5.
2. **Directive + element host compatibility (`[data-slot="..."]`):** Spartan Helm components often support both custom element tags (`hlm-accordion`) and attribute directives (`div[hlmAccordion]`); anchor `@CssIdentifier` on `[data-slot="..."]` where available so both forms work — verified across Tasks 1–7.
3. **Disabled tabs, accordion items, and menu items:** Disabled items signaled via `disabled`, `aria-disabled="true"`, or `data-disabled` must report `disabled` via `should { be disabled }` — verified in Tasks 1, 2, and 6.
4. **Hover-triggered overlays (`HoverCard`, `Tooltip`):** Hovering the trigger via `hoverOn` must open the overlay and expose its text/content without requiring clicks — verified in Task 5.
5. **Command search filtering & empty state (`Command`):** Typing into `Command` search input must filter visible items reactively and show the empty state when no items match — verified in Task 7.

---

### Task 1: Disclosure (`Accordion`, `AccordionItem`, `Collapsible`)

**Files:**
- Modify: `src/test/webapp/` (generate Spartan `accordion` and `collapsible` via `@spartan-ng/cli`, add `/accordion` and `/collapsible` showcase pages & sidebar links)
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/disclosure/Accordion.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/disclosure/AccordionItem.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/disclosure/Collapsible.groovy`
- Modify: `src/main/groovy/sc/tyro/bundle/spartan/SpartanDsl.groovy` (add `accordion(String)`, `collapsible(String)`)
- Test: `src/test/groovy/sc/tyro/bundle/spartan/DisclosureTest.groovy`

**Interfaces:**
- Consumes: `sc.tyro.core.support.state.CollapseSupport` (`collapsed()`, `expanded()`), `TitleSupport`, `TextSupport`, `SpartanDom`
- Produces:
  - `@CssIdentifier('[data-slot="accordion"]') class Accordion extends Component` (`items()`, `item(String title)`)
  - `@CssIdentifier('[data-slot="accordion-item"]') class AccordionItem extends Component implements CollapseSupport, TitleSupport, TextSupport` (`toggle()`, `expand()`, `collapse()`)
  - `@CssIdentifier('[data-slot="collapsible"]') class Collapsible extends Component implements CollapseSupport, TextSupport` (`toggle()`, `expand()`, `collapse()`)
  - `SpartanDsl.accordion(String selector)`, `SpartanDsl.collapsible(String selector)`

- [ ] **Step 1: Generate Spartan `accordion` and `collapsible` primitives and create `/accordion` & `/collapsible` showcase pages**
- [ ] **Step 2: Write failing `DisclosureTest.groovy` asserting expand/collapse on `AccordionItem` (including disabled item) and `Collapsible`**
- [ ] **Step 3: Run test to verify RED (`./mvnw test -Dskip.frontend=true -Dtest=DisclosureTest`)**
- [ ] **Step 4: Implement `Accordion.groovy`, `AccordionItem.groovy`, `Collapsible.groovy`, and `SpartanDsl` factories**
- [ ] **Step 5: Run `./mvnw test license:check -Dskip.frontend=true -Dtest=DisclosureTest` and verify GREEN**
- [ ] **Step 6: Commit (`feat: add Spartan Accordion and Collapsible components`)**

---

### Task 2: `Tabs` (`Tabs`, `Tab`)

**Files:**
- Modify: `src/test/webapp/` (generate Spartan `tabs`, add `/tabs` showcase page with `"Account"`, `"Password"`, and disabled `"Billing"` tabs + panel content)
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/disclosure/Tabs.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/disclosure/Tab.groovy`
- Modify: `src/main/groovy/sc/tyro/bundle/spartan/SpartanDsl.groovy` (add `tabs(String)`)
- Test: `src/test/groovy/sc/tyro/bundle/spartan/TabsTest.groovy`

**Interfaces:**
- Consumes: `ItemSupport`, `Selectable`, `CustomSelectable`, `sc.tyro.core.component.Item`, `SpartanDom`
- Produces:
  - `@CssIdentifier('[data-slot="tabs"]') class Tabs extends Component implements ItemSupport, Selectable` (`activePanelText()`)
  - `@CssIdentifier('[data-slot="tabs-trigger"]') class Tab extends Item implements CustomSelectable`
  - `SpartanDsl.tabs(String selector)`

- [ ] **Step 1: Generate Spartan `tabs` and create `/tabs` showcase page**
- [ ] **Step 2: Write failing `TabsTest.groovy` asserting initial selected tab, `on t select 'Password'`, active panel content, and disabled `'Billing'` tab**
- [ ] **Step 3: Run test to verify RED**
- [ ] **Step 4: Implement `Tabs.groovy`, `Tab.groovy`, and `SpartanDsl.tabs`**
- [ ] **Step 5: Run `./mvnw test license:check -Dskip.frontend=true -Dtest=TabsTest` and verify GREEN**
- [ ] **Step 6: Commit (`feat: add Spartan Tabs component and showcase tests`)**

---

### Task 3: Modals (`Dialog`, `AlertDialog`)

**Files:**
- Modify: `src/test/webapp/` (generate Spartan `dialog` and `alert-dialog`, add `/dialog` and `/alert-dialog` showcase pages)
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/overlay/Dialog.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/overlay/AlertDialog.groovy`
- Modify: `src/main/groovy/sc/tyro/bundle/spartan/SpartanDsl.groovy` (add `dialog()`, `alertDialog()`, `close(Dialog)`)
- Test: `src/test/groovy/sc/tyro/bundle/spartan/DialogTest.groovy`

**Interfaces:**
- Consumes: `TitleSupport`, `TextSupport`, `sc.tyro.core.Tyro.*`
- Produces:
  - `@CssIdentifier('[data-slot="dialog-content"]') class Dialog extends Component implements TitleSupport, TextSupport` (`close()`)
  - `@CssIdentifier('[data-slot="alert-dialog-content"]') class AlertDialog extends Component implements TitleSupport, TextSupport` (`cancel()`, `confirm()`)
  - `SpartanDsl.dialog()`, `SpartanDsl.alertDialog()`, `SpartanDsl.close(Dialog)`

- [ ] **Step 1: Generate Spartan `dialog` and `alert-dialog` and create `/dialog` & `/alert-dialog` showcase pages**
- [ ] **Step 2: Write failing `DialogTest.groovy` opening dialog/alert-dialog via `clickOn button(...)`, asserting title/text, and closing/confirming**
- [ ] **Step 3: Run test to verify RED**
- [ ] **Step 4: Implement `Dialog.groovy`, `AlertDialog.groovy`, and `SpartanDsl` helpers**
- [ ] **Step 5: Run `./mvnw test license:check -Dskip.frontend=true -Dtest=DialogTest` and verify GREEN**
- [ ] **Step 6: Commit (`feat: add Spartan Dialog and AlertDialog components`)**

---

### Task 4: Slide-Over Panels (`Sheet`, `Drawer`)

**Files:**
- Modify: `src/test/webapp/` (generate Spartan `sheet` and `drawer`, add `/sheet` and `/drawer` showcase pages)
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/overlay/Sheet.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/overlay/Drawer.groovy`
- Modify: `src/main/groovy/sc/tyro/bundle/spartan/SpartanDsl.groovy` (add `sheet()`, `drawer()`)
- Test: `src/test/groovy/sc/tyro/bundle/spartan/SheetAndDrawerTest.groovy`

**Interfaces:**
- Consumes: `TitleSupport`, `TextSupport`
- Produces:
  - `@CssIdentifier('[data-slot="sheet-content"]') class Sheet extends Component implements TitleSupport, TextSupport` (`close()`)
  - `@CssIdentifier('[data-slot="drawer-content"]') class Drawer extends Component implements TitleSupport, TextSupport` (`close()`)
  - `SpartanDsl.sheet()`, `SpartanDsl.drawer()`

- [ ] **Step 1: Generate Spartan `sheet` and `drawer` and create `/sheet` & `/drawer` showcase pages**
- [ ] **Step 2: Write failing `SheetAndDrawerTest.groovy` opening Sheet and Drawer, asserting title/content, and closing**
- [ ] **Step 3: Run test to verify RED**
- [ ] **Step 4: Implement `Sheet.groovy`, `Drawer.groovy`, and `SpartanDsl` helpers**
- [ ] **Step 5: Run `./mvnw test license:check -Dskip.frontend=true -Dtest=SheetAndDrawerTest` and verify GREEN**
- [ ] **Step 6: Commit (`feat: add Spartan Sheet and Drawer components`)**

---

### Task 5: Floating Overlays (`Popover`, `HoverCard`, `Tooltip`)

**Files:**
- Modify: `src/test/webapp/` (generate Spartan `popover`, `hover-card`, and `tooltip`, add `/popover`, `/hover-card`, and `/tooltip` showcase pages)
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/overlay/Popover.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/overlay/HoverCard.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/overlay/Tooltip.groovy`
- Modify: `src/main/groovy/sc/tyro/bundle/spartan/SpartanDsl.groovy` (add `popover()`, `hoverCard()`, `tooltip()`)
- Test: `src/test/groovy/sc/tyro/bundle/spartan/FloatingOverlayTest.groovy`

**Interfaces:**
- Consumes: `TextSupport`, `Tyro.clickOn`, `Tyro.hoverOn`
- Produces:
  - `@CssIdentifier('[data-slot="popover-content"]') class Popover extends Component implements TextSupport`
  - `@CssIdentifier('[data-slot="hover-card-content"]') class HoverCard extends Component implements TextSupport`
  - `@CssIdentifier('[data-slot="tooltip-content"]') class Tooltip extends Component implements TextSupport`
  - `SpartanDsl.popover()`, `SpartanDsl.hoverCard()`, `SpartanDsl.tooltip()`

- [ ] **Step 1: Generate Spartan `popover`, `hover-card`, `tooltip` and create showcase pages**
- [ ] **Step 2: Write failing `FloatingOverlayTest.groovy` testing click-to-open Popover and hover-to-open HoverCard & Tooltip**
- [ ] **Step 3: Run test to verify RED**
- [ ] **Step 4: Implement `Popover.groovy`, `HoverCard.groovy`, `Tooltip.groovy`, and `SpartanDsl` helpers**
- [ ] **Step 5: Run `./mvnw test license:check -Dskip.frontend=true -Dtest=FloatingOverlayTest` and verify GREEN**
- [ ] **Step 6: Commit (`feat: add Spartan Popover, HoverCard, and Tooltip components`)**

---

### Task 6: Menus (`DropdownMenu`, `ContextMenu`, `MenuItem`, `Menubar`, `NavigationMenu`)

**Files:**
- Modify: `src/test/webapp/` (generate Spartan `dropdown-menu`, `context-menu`, `menubar`, `navigation-menu`, add showcase pages `/dropdown-menu`, `/context-menu`, `/menubar`, `/navigation-menu`)
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/overlay/DropdownMenu.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/overlay/ContextMenu.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/overlay/MenuItem.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/navigation/Menubar.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/navigation/NavigationMenu.groovy`
- Modify: `src/main/groovy/sc/tyro/bundle/spartan/SpartanDsl.groovy` (add `dropdownMenu()`, `contextMenu()`, `menubar(String)`, `navigationMenu(String)`)
- Test: `src/test/groovy/sc/tyro/bundle/spartan/MenuTest.groovy`

**Interfaces:**
- Consumes: `ItemSupport`, `Selectable`, `CustomSelectable`, `Tyro.clickOn`, `Tyro.rightClickOn`
- Produces:
  - `DropdownMenu`, `ContextMenu`, `MenuItem`, `Menubar`, `NavigationMenu` + `SpartanDsl` factories

- [ ] **Step 1: Generate Spartan `dropdown-menu`, `context-menu`, `menubar`, `navigation-menu` and create showcase pages**
- [ ] **Step 2: Write failing `MenuTest.groovy` testing click-opened DropdownMenu (including disabled item), right-click ContextMenu, Menubar trigger + item selection, and NavigationMenu**
- [ ] **Step 3: Run test to verify RED**
- [ ] **Step 4: Implement `DropdownMenu`, `ContextMenu`, `MenuItem`, `Menubar`, `NavigationMenu`, and `SpartanDsl` helpers**
- [ ] **Step 5: Run `./mvnw test license:check -Dskip.frontend=true -Dtest=MenuTest` and verify GREEN**
- [ ] **Step 6: Commit (`feat: add Spartan DropdownMenu, ContextMenu, Menubar, and NavigationMenu`)**

---

### Task 7: `Command` (`Command`, `CommandItem`, `CommandGroup`)

**Files:**
- Modify: `src/test/webapp/` (generate Spartan `command`, add `/command` showcase page with grouped commands, search filtering, and empty state)
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/navigation/Command.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/navigation/CommandItem.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/navigation/CommandGroup.groovy`
- Modify: `src/main/groovy/sc/tyro/bundle/spartan/SpartanDsl.groovy` (add `command(String)`)
- Test: `src/test/groovy/sc/tyro/bundle/spartan/CommandTest.groovy`

**Interfaces:**
- Consumes: `ItemSupport`, `GroupSupport`, `Selectable`, `CustomSelectable`, `EmptySupport`
- Produces:
  - `@CssIdentifier('[data-slot="command"]') class Command extends Component implements ItemSupport, GroupSupport, Selectable, EmptySupport` (`search(String)`, `clearSearch()`)
  - `@CssIdentifier('[data-slot="command-item"]') class CommandItem extends Item implements CustomSelectable`
  - `@CssIdentifier('[data-slot="command-group"]') class CommandGroup extends Group`
  - `SpartanDsl.command(String selector)`

- [ ] **Step 1: Generate Spartan `command` and create `/command` showcase page**
- [ ] **Step 2: Write failing `CommandTest.groovy` asserting groups, search filtering, empty state on non-matching query, and selecting a filtered command item**
- [ ] **Step 3: Run test to verify RED**
- [ ] **Step 4: Implement `Command.groovy`, `CommandItem.groovy`, `CommandGroup.groovy`, and `SpartanDsl.command`**
- [ ] **Step 5: Run `./mvnw test license:check -Dskip.frontend=true -Dtest=CommandTest` and verify GREEN**
- [ ] **Step 6: Commit (`feat: add Spartan Command component and showcase tests`)**

---

### Task 8: Full Wave 2 Verification & `README.md`

**Files:**
- Modify: `README.md` (add Wave 2 component table and usage snippets)

- [ ] **Step 1: Update `README.md` with Wave 2 components**
- [ ] **Step 2: Run full `./mvnw clean package license:check` and verify all Wave 1 + Wave 2 tests, CodeNarc, JaCoCo, and license checks pass**
- [ ] **Step 3: Commit (`docs: document Wave 2 spartan1-bundle components`)**
