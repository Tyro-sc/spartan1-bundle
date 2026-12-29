# Spartan UI Bundle (`spartan1-bundle`) — Wave 3 Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Implement Wave 3 of `sc.tyro:spartan1-bundle` — 17 Spartan Helm 1.x advanced selection, date, navigation, media, feedback, and container components (`Progress`, `Alert`, `Badge`, `Spinner`, `Empty`, `Card`, `Avatar`, `Field`, `Toast`/`Sonner`, `Breadcrumb`, `Pagination`, `Sidebar`, `Carousel`, `Autocomplete`, `Combobox`, `Calendar`, `DatePicker`) with `SpartanDsl` factories/actions, Angular showcase pages, and Chrome/Firefox integration tests.

**Architecture:** Extends the single-module Maven + Angular 22 + Spartan UI 1.11.3 showcase architecture established in Waves 1 and 2. Components live under `sc.tyro.bundle.spartan.component.{feedback,navigation,data}`, anchor on Spartan's `data-slot` / `hlm-*` / ARIA contracts, and implement `tyro-core` semantic base classes and support interfaces (`ProgressBar`, `TitleSupport`, `TextSupport`, `LabelSupport`, `ErrorMessageSupport`, `ValidSupport`, `CollapseSupport`, `ValueSupport`, `ItemSupport`, `Selectable`, `CustomSelectable`).

**Tech Stack:** Java 17, Groovy 6.0.2, `sc.tyro:tyro-web:1.8.0`, JUnit 6.1.3, Javalin 7.3.0, Selenium 4.55.0, WebDriverManager 6.1.0, Angular 22, Tailwind CSS v4, `@angular/cdk`, `@spartan-ng/brain` 1.11.3, `@spartan-ng/cli` 1.11.3.

**Spec:** [`docs/superpowers/specs/2026-12-28-spartan1-bundle-design.md`](../specs/2026-12-28-spartan1-bundle-design.md)

## Global Constraints

- Java 17 target (`maven.compiler.source=17`); Groovy `6.0.2`; do not modify `tyro-core` or `tyro-web`.
- Apache 2.0 license header (`Copyright © ${year} Ovea (d.avenante@gmail.com)`) required on all `.groovy` files; `./mvnw clean package license:check` (CodeNarc + JaCoCo + license check) must pass.
- Never use Tailwind utility classes in selectors or state checks; anchor on `data-slot`, `hlm-*`, `role`, and Brain's ARIA / `data-state` / `data-disabled` / `data-invalid` contracts.
- Every concrete component class must declare `@CssIdentifier('...')` directly on the class and have a public no-arg constructor.
- All Groovy tests must use explicit `assert`, `assertThat`, or `should { ... }` assertions.
- Work on `feat/wave3-spartan-bundle` using Conventional Commits.
- Borderline scope (user-approved): include `Field` and `Empty`; skip layout-only `InputGroup`, `ButtonGroup`, `Item`, and TanStack `DataTable`.

## Review Focus

1. **`Progress` extending `tyro-core` `ProgressBar`:** `progressBar(label)` and `value`/`max` matchers must work seamlessly with `hlm-progress` without duplicate native HTML5 matches — verified in Task 1.
2. **Dynamic Sonner `Toast` lifecycle:** Triggering a toast via button click must render `[data-sonner-toast]`, expose title/description, and dismiss cleanly — verified in Task 3.
3. **Portaled popups (`Autocomplete`, `Combobox`, `DatePicker`):** Selecting filtered options or calendar days inside CDK overlays must update the host control's value and close the popup cleanly — verified in Tasks 6 and 7.
4. **`Sidebar` collapse/expand state & `Carousel` navigation bounds:** `Sidebar` must report `CollapseSupport` (`expanded`/`collapsed`) and `Carousel` must expose `next()`/`previous()` and disabled bounds — verified in Tasks 4 and 5.
5. **`Field` validation & error messages:** `Field` must surface `label()`, `errorMessage()`, and `valid()` from `data-invalid` / `aria-invalid` and `[data-slot="field-error"]` — verified in Task 2.

---

### Task 1: Feedback Primitives (`Progress`, `Alert`, `Badge`, `Spinner`, `Empty`)
- Generate `progress`, `alert`, `badge`, `spinner`, `empty` via `@spartan-ng/cli`.
- Create showcase pages + routes + sidebar links.
- TDD: `FeedbackPrimitivesTest.groovy` (RED → GREEN), `Progress.groovy`, `Alert.groovy`, `Badge.groovy`, `Spinner.groovy`, `Empty.groovy`, `SpartanDsl.groovy`.

### Task 2: Containers & Form Field (`Card`, `Avatar`, `Field`)
- Generate `card`, `avatar`, `field` via `@spartan-ng/cli`.
- Create showcase pages + routes + sidebar links.
- TDD: `ContainersAndFieldTest.groovy` (RED → GREEN), `Card.groovy`, `Avatar.groovy`, `Field.groovy`, `SpartanDsl.groovy`.

### Task 3: Toast Notifications (`Toast` via `sonner`)
- Generate `sonner` via `@spartan-ng/cli` (install `ngx-sonner` if required by Helm).
- Create `/sonner` showcase page + route + sidebar link.
- TDD: `ToastTest.groovy` (RED → GREEN), `Toast.groovy`, `SpartanDsl.groovy`.

### Task 4: Navigation (`Breadcrumb`, `Pagination`, `Sidebar`)
- Generate `breadcrumb`, `pagination`, `sidebar` via `@spartan-ng/cli`.
- Create showcase pages + routes + sidebar links.
- TDD: `NavigationTest.groovy` (RED → GREEN), `Breadcrumb.groovy`, `Pagination.groovy`, `Sidebar.groovy`, `SpartanDsl.groovy`.

### Task 5: Media (`Carousel`)
- Generate `carousel` via `@spartan-ng/cli` (install `embla-carousel-angular` if required by Helm).
- Create `/carousel` showcase page + route + sidebar link.
- TDD: `CarouselTest.groovy` (RED → GREEN), `Carousel.groovy`, `SpartanDsl.groovy`.

### Task 6: Advanced Selection (`Autocomplete`, `Combobox`)
- Generate `autocomplete`, `combobox` via `@spartan-ng/cli`.
- Create `/autocomplete` and `/combobox` showcase pages + routes + sidebar links.
- TDD: `AdvancedSelectionTest.groovy` (RED → GREEN), `Autocomplete.groovy`, `AutocompleteItem.groovy`, `Combobox.groovy`, `ComboboxItem.groovy`, `SpartanDsl.groovy`.

### Task 7: Date Controls (`Calendar`, `DatePicker`)
- Generate `calendar`, `date-picker` via `@spartan-ng/cli`.
- Create `/calendar` and `/date-picker` showcase pages + routes + sidebar links.
- TDD: `DateControlsTest.groovy` (RED → GREEN), `Calendar.groovy`, `DatePicker.groovy`, `SpartanDsl.groovy`.

### Task 8: Full Wave 3 Verification & `README.md`
- Update `README.md` with Wave 3 component table and usage snippets.
- Run full `./mvnw clean package license:check` and verify all Wave 1 + Wave 2 + Wave 3 tests, CodeNarc, JaCoCo, and license checks pass.
- Dispatch one fresh whole-branch review subagent, fix Critical/Important findings, re-verify, clean up ledger, and report to user.
