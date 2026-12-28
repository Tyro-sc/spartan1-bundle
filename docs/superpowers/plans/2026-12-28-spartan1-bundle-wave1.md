# Spartan UI Bundle (`spartan1-bundle`) — Wave 1 Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build Wave 1 of `sc.tyro:spartan1-bundle` — the Maven/Angular showcase app foundation, `SpartanBundle`/`SpartanDsl`/`SpartanTestExtension`, native HTML5 wrapper verification, and 7 core Spartan Helm form & selection components validated end-to-end in Chrome and Firefox.

**Architecture:** Single-module Maven project (`pom.xml`) that builds a real Angular + Tailwind CSS v4 + Spartan UI 1.x showcase app (`src/test/webapp` → `target/test-classes/webapp`) via `frontend-maven-plugin` during `generate-test-resources`. `SpartanTestExtension` serves `/webapp` via Javalin with SPA fallback and launches Chrome/Firefox via WebDriverManager, while concrete Groovy components under `sc.tyro.bundle.spartan.component.*` extend `tyro-core` semantic abstractions and query Spartan Brain's stable `hlm-*` / ARIA / `data-state` DOM contracts.

**Tech Stack:** Java 17, Groovy 6.0.2, `sc.tyro:tyro-web:1.8.0` (`tyro-core`), JUnit 6.1.3, Javalin 7.3.0, Selenium 4.55.0, WebDriverManager 6.1.0, `frontend-maven-plugin`, Angular CLI, Tailwind CSS v4, `@spartan-ng/brain`, `@spartan-ng/cli`.

**Spec:** [`docs/superpowers/specs/2026-12-28-spartan1-bundle-design.md`](../specs/2026-12-28-spartan1-bundle-design.md)

## Global Constraints

- Java 17 target (`maven.compiler.source=17`); Groovy `6.0.2`; do not modify `tyro-core` or `tyro-web` (build strictly on `sc.tyro:tyro-web:1.8.0`).
- Apache 2.0 license header (`owner=Ovea`, `email=d.avenante@gmail.com`) required on all `.groovy` files; `license-maven-plugin`, `codenarc-maven-plugin`, and `jacoco-maven-plugin` must pass on `./mvnw clean package`.
- Never use Tailwind utility classes in selectors or state checks; anchor on `hlm-*` host elements, `data-slot`, `role`, and Brain's ARIA / `data-state` / `data-disabled` / `data-invalid` attributes.
- Every concrete component class must declare `@CssIdentifier('...')` directly on the class and provide a public no-arg constructor; every `StateMatcher` must have a public no-arg constructor and pass concrete `Class<S>` to `super(expectedType)`.
- All Groovy tests must use explicit `assert`, `assertThat`, or `should { ... }` assertions.
- Work on a feature branch off `main` using Conventional Commits (`feat:`, `fix:`, `chore:`, `test:`, `docs:`).

## Review Focus

1. **HTML5 + Spartan duplicate matches (`findAll(CheckBox)` / `findAll(Radio)` / `findAll(Switch)`):** When a Spartan control wraps an internal hidden `<input>` or shares a page with native HTML5 controls, `findAll(...)` must not return duplicate hidden-input matches — verified in Tasks 2, 3, and 4 (introducing `SpartanSeleniumProvider` if live Spartan DOM triggers duplicates).
2. **Angular CDK overlay detachment (`Select`):** `hlm-select` portals options into `.cdk-overlay-container` only while open; `on select select '...'` must open the trigger if closed, select from the active overlay, and ignore closed/unrelated overlays — verified in Task 5.
3. **ARIA / `data-disabled` disabled state:** Custom Spartan controls often signal disabled via `aria-disabled="true"` or `data-disabled` rather than native `[disabled]`; disabled components must report `disabled` via `should { be disabled }` and not change state when interacted with — verified in Tasks 2, 3, 4, 5, and 7.
4. **Special characters in labels & option values:** Quotes (`'`, `"`) and surrounding whitespace in labels or option text must not break JS evaluation or `findByLabel` / `select` — verified in Tasks 2 and 5.
5. **SPA routing & deep links under Javalin:** Navigating directly to component routes (`/checkbox`, `/select`, etc.) and via left-sidebar clicks must work cleanly without 404s in both local and Dockerized Chrome/Firefox — verified in Task 1.

---

### Task 1: Foundation — Maven Frontend Build, Angular Spartan Showcase Shell, `SpartanBundle`, `SpartanDsl`, and `SpartanTestExtension`

**Files:**
- Modify: `pom.xml` (add `frontend-maven-plugin` for `src/test/webapp` → `target/test-classes/webapp`, optional `-Dskip.frontend=false`, and `license-maven-plugin` exclusions for `src/test/webapp/**` and `docs/**`)
- Create: `src/test/webapp/` (Angular + Tailwind CSS v4 + `@spartan-ng/brain` + `@spartan-ng/cli` showcase app: left sidebar navigation menu + `<router-outlet>` main content + `/native` sample page using `hlmBtn`, `hlmInput`, `hlmLabel`, `hlmTable`)
- Create: `src/main/groovy/sc/tyro/bundle/spartan/SpartanBundle.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/SpartanDsl.groovy`
- Create: `src/test/groovy/sc/tyro/bundle/spartan/SpartanTestExtension.groovy`
- Test: `src/test/groovy/sc/tyro/bundle/spartan/ShowcaseSmokeTest.groovy`

**Interfaces:**
- Consumes: `sc.tyro.web.WebBundle.init(WebDriver, Closure)`, `sc.tyro.core.Tyro.*`, `io.javalin.Javalin`, `io.github.bonigarcia.wdm.WebDriverManager`
- Produces:
  - `SpartanBundle.init(WebDriver webDriver, Closure customizer = null) : TyroConfig`
  - `SpartanDsl` (static facade class, expanded in Tasks 4, 7, 8)
  - `SpartanTestExtension` (`public static String BASE_URL`, JUnit 6 `BeforeAllCallback`/`AfterAllCallback`, Javalin serving `/webapp` with `spaRoot` fallback to `/webapp/index.html`, Chrome/Firefox via `browser` env var, `CI` Docker mode)
  - Angular showcase shell with left sidebar `<nav>` links and routes `/native`, `/checkbox`, `/switch`, `/radio-group`, `/select`, `/slider`, `/toggle`, `/input-otp`

- [ ] **Step 1: Scaffold Angular + Tailwind CSS v4 + Spartan UI 1.x showcase app in `src/test/webapp`**

Create a standalone Angular CLI app in `src/test/webapp` configured with Tailwind CSS v4, `@angular/cdk`, `@spartan-ng/brain`, and `@spartan-ng/cli`. Generate Helm UI primitives needed for the shell and `/native` page (`button`, `input`, `label`, `table`) via `ng g @spartan-ng/cli:ui`. Build the layout with a persistent left sidebar `<nav>` listing showcase routes and a `<main><router-outlet /></main>` area. Configure `angular.json` output path (or Maven copy) so `npm run build` outputs directly to `target/test-classes/webapp` (flattened `index.html` + bundles at the root of `webapp/`).

- [ ] **Step 2: Configure `pom.xml` for automated frontend build and license exclusions**

Add `frontend-maven-plugin` bound to `generate-test-resources` (`install-node-and-npm`, `npm ci`, `npm run build`) with `<skip>${skip.frontend}</skip>` (default `false`). Add `<exclude>src/test/webapp/**</exclude>` and `<exclude>docs/**</exclude>` to `license-maven-plugin`.

- [ ] **Step 3: Implement `SpartanBundle.groovy`, `SpartanDsl.groovy`, and `SpartanTestExtension.groovy`**

- `SpartanBundle.init(WebDriver, Closure = null)` delegates to `WebBundle.init(webDriver)` and applies any customizer closure.
- `SpartanDsl` starts as an empty public static facade class in `sc.tyro.bundle.spartan`.
- `SpartanTestExtension` mirrors `tyro-web`'s `TyroWebTestExtension`, adding Javalin SPA fallback (`config.spaRoot.addFile("/", "/webapp/index.html", CLASSPATH)`) and calling `SpartanBundle.init(webDriver)`.

- [ ] **Step 4: Write `ShowcaseSmokeTest.groovy` validating navigation, deep-linking, and native HTML5 wrappers**

```groovy
@ExtendWith(SpartanTestExtension)
class ShowcaseSmokeTest {
    @Test
    void 'sidebar navigation and deep link render native HTML5 Spartan wrappers'() {
        visit "${SpartanTestExtension.BASE_URL}native"
        button('Save').should { be visible; be enabled }
        TextField name = field('Full Name')
        enter 'Ada Lovelace' into name
        name.should { have value('Ada Lovelace') }
        DataGrid grid = $('#native-table') as DataGrid
        grid.should { have 2.rows }
    }
}
```

- [ ] **Step 5: Run Maven build & test to verify foundation passes**

Run: `./mvnw test license:check -Dtest=ShowcaseSmokeTest`
Expected: Frontend builds into `target/test-classes/webapp`, Javalin serves `/native`, `ShowcaseSmokeTest` PASSES, `license:check` PASSES.

- [ ] **Step 6: Commit**

```bash
git add pom.xml src/main/groovy/sc/tyro/bundle/spartan/ src/test/groovy/sc/tyro/bundle/spartan/ src/test/webapp/
git commit -m "feat: scaffold spartan1-bundle foundation and angular showcase shell"
```

---

### Task 2: `CheckBox` (`hlm-checkbox`) + HTML5 Coexistence Verification

**Files:**
- Modify: `src/test/webapp/` (generate Spartan `checkbox` Helm component via `@spartan-ng/cli`, add `/checkbox` route & sidebar link with default unchecked, pre-checked, disabled, invalid, special-char label `"Accept 'Terms' & \"Privacy\""`, and a mixed native `<input type="checkbox">` on the same page)
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/form/CheckBox.groovy`
- Modify (if needed): `src/main/groovy/sc/tyro/bundle/spartan/SpartanBundle.groovy` and create `src/main/groovy/sc/tyro/bundle/spartan/internal/SpartanSeleniumProvider.groovy` if live Spartan DOM causes `findAll(sc.tyro.core.component.CheckBox)` to double-match an internal hidden `<input>`
- Test: `src/test/groovy/sc/tyro/bundle/spartan/CheckBoxTest.groovy`

**Interfaces:**
- Consumes: `sc.tyro.core.component.CheckBox` (`checked()`, `label()`, `valid()`, `errorMessage()`), `sc.tyro.web.CssIdentifier`
- Produces:
  - `@CssIdentifier('hlm-checkbox') class CheckBox extends sc.tyro.core.component.CheckBox`
  - Overrides `disabled()` if Brain sets `data-disabled` / `aria-disabled="true"` rather than native `[disabled]`

- [ ] **Step 1: Add Spartan `checkbox` component and `/checkbox` showcase page**

Generate `checkbox` via `@spartan-ng/cli` into `src/test/webapp/src/libs/ui/` and add `/checkbox` sample page with: unchecked `"Subscribe to newsletter"`, pre-checked `"Remember me"`, disabled `"Disabled option"`, invalid `"Required consent"` (with error message), special-char label `"Accept 'Terms' & \"Privacy\""`, and one native `<input type="checkbox" id="native-cb">` with label `"Native checkbox"`.

- [ ] **Step 2: Write failing `CheckBoxTest.groovy`**

```groovy
@ExtendWith(SpartanTestExtension)
class CheckBoxTest {
    @BeforeEach void open() { visit "${SpartanTestExtension.BASE_URL}checkbox" }

    @Test void 'check and uncheck spartan checkbox via Tyro DSL'() {
        sc.tyro.core.component.CheckBox cb = findByLabel('Subscribe to newsletter', sc.tyro.core.component.CheckBox)
        cb.should { be visible; be unchecked }
        check cb
        cb.should { be checked }
        uncheck cb
        cb.should { be unchecked }
    }

    @Test void 'disabled, invalid, special-char label, and no duplicate HTML5 matches'() {
        findByLabel('Disabled option', sc.tyro.core.component.CheckBox).should { be disabled }
        findByLabel('Required consent', sc.tyro.core.component.CheckBox).should { be invalid }
        findByLabel("Accept 'Terms' & \"Privacy\"", sc.tyro.core.component.CheckBox).should { be unchecked }
        assert findAll(sc.tyro.core.component.CheckBox).size() == 6
    }
}
```

- [ ] **Step 3: Run test to verify it fails**

Run: `./mvnw test -Dtest=CheckBoxTest`
Expected: FAIL (no Spartan `CheckBox` implementation yet).

- [ ] **Step 4: Implement `CheckBox.groovy` (and `SpartanSeleniumProvider` if hidden `<input>` duplicates occur)**

Inspect the live DOM rendered by `hlm-checkbox` (host element, inner `[role="checkbox"]`, `aria-checked`, `data-state`, `data-disabled`, `aria-invalid`, associated `<label>`). Implement `checked()`, `label()`, `valid()`, `errorMessage()`, and `disabled()` (if `hlm-checkbox` uses `data-disabled`/`aria-disabled`). If `findAll(CheckBox)` returns >6 due to an internal hidden `<input type="checkbox">` inside `hlm-checkbox`, add `SpartanSeleniumProvider extends SeleniumProvider` filtering out HTML5 matches nested inside `hlm-*` hosts and wire it in `SpartanBundle.init`.

- [ ] **Step 5: Run test to verify it passes**

Run: `./mvnw test license:check -Dtest=CheckBoxTest`
Expected: PASS (all assertions including exact `findAll` count = 6).

- [ ] **Step 6: Commit**

```bash
git add src/main/groovy/sc/tyro/bundle/spartan/ src/test/groovy/sc/tyro/bundle/spartan/CheckBoxTest.groovy src/test/webapp/
git commit -m "feat: add Spartan CheckBox component and showcase tests"
```

---

### Task 3: `Switch` (`hlm-switch`)

**Files:**
- Modify: `src/test/webapp/` (generate Spartan `switch` Helm component, add `/switch` route & sidebar link with off `"Airplane Mode"`, pre-on `"Notifications"`, and disabled `"Locked Setting"`)
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/form/Switch.groovy`
- Test: `src/test/groovy/sc/tyro/bundle/spartan/SwitchTest.groovy`

**Interfaces:**
- Consumes: `sc.tyro.core.component.Switch` (`on()`, `label()`), `SpartanBundle` / `SpartanSeleniumProvider`
- Produces: `@CssIdentifier('hlm-switch') class Switch extends sc.tyro.core.component.Switch`

- [ ] **Step 1: Add Spartan `switch` component and `/switch` showcase page**

Generate `switch` via `@spartan-ng/cli` and create `/switch` page with `"Airplane Mode"` (off), `"Notifications"` (on), and `"Locked Setting"` (disabled).

- [ ] **Step 2: Write failing `SwitchTest.groovy`**

```groovy
@ExtendWith(SpartanTestExtension)
class SwitchTest {
    @BeforeEach void open() { visit "${SpartanTestExtension.BASE_URL}switch" }

    @Test void 'switch on, switch off, and verify disabled state'() {
        sc.tyro.core.component.Switch sw = findByLabel('Airplane Mode', sc.tyro.core.component.Switch)
        sw.should { be visible; be off }
        switchOn sw
        sw.should { be on }
        switchOff sw
        sw.should { be off }
        findByLabel('Notifications', sc.tyro.core.component.Switch).should { be on }
        findByLabel('Locked Setting', sc.tyro.core.component.Switch).should { be disabled }
        assert findAll(sc.tyro.core.component.Switch).size() == 3
    }
}
```

- [ ] **Step 3: Run test to verify it fails**

Run: `./mvnw test -Dtest=SwitchTest`
Expected: FAIL.

- [ ] **Step 4: Implement `Switch.groovy`**

Implement `@CssIdentifier('hlm-switch') class Switch extends sc.tyro.core.component.Switch` reading `aria-checked`/`data-state` for `on()`, associated label for `label()`, and `data-disabled`/`aria-disabled` for `disabled()`.

- [ ] **Step 5: Run test to verify it passes**

Run: `./mvnw test license:check -Dtest=SwitchTest`
Expected: PASS.

- [ ] **Step 6: Commit**

```bash
git add src/main/groovy/sc/tyro/bundle/spartan/component/form/Switch.groovy src/test/groovy/sc/tyro/bundle/spartan/SwitchTest.groovy src/test/webapp/
git commit -m "feat: add Spartan Switch component and showcase tests"
```

---

### Task 4: `RadioGroup` & `Radio` (`hlm-radio-group`, `hlm-radio`)

**Files:**
- Modify: `src/test/webapp/` (generate Spartan `radio-group` Helm component, add `/radio-group` route & sidebar link with group `"Plan"` containing `"Free"`, `"Pro"` (pre-checked), `"Enterprise"` (disabled))
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/form/Radio.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/form/RadioGroup.groovy`
- Modify: `src/main/groovy/sc/tyro/bundle/spartan/SpartanDsl.groovy` (add `radioGroup(...)` factory)
- Test: `src/test/groovy/sc/tyro/bundle/spartan/RadioGroupTest.groovy`

**Interfaces:**
- Consumes: `sc.tyro.core.component.Radio` (`checked()`, `label()`, `valid()`, `errorMessage()`), `sc.tyro.core.support.property.ValueSupport`
- Produces:
  - `@CssIdentifier('hlm-radio') class Radio extends sc.tyro.core.component.Radio`
  - `@CssIdentifier('hlm-radio-group') class RadioGroup extends Component implements ValueSupport` with `List<Radio> radios()` and `Radio selectedRadio()`
  - `SpartanDsl.radioGroup(String idOrLabel)` (or `By` / CSS selector helper)

- [ ] **Step 1: Add Spartan `radio-group` component and `/radio-group` showcase page**

Generate `radio-group` via `@spartan-ng/cli` and create `/radio-group` page with `#plan-group` containing `"Free"`, `"Pro"` (initially checked), and `"Enterprise"` (disabled).

- [ ] **Step 2: Write failing `RadioGroupTest.groovy`**

```groovy
@ExtendWith(SpartanTestExtension)
class RadioGroupTest {
    @BeforeEach void open() { visit "${SpartanTestExtension.BASE_URL}radio-group" }

    @Test void 'check radio option and inspect group value and disabled option'() {
        RadioGroup group = $('#plan-group') as RadioGroup
        group.should { have value('pro') }
        sc.tyro.core.component.Radio free = findByLabel('Free', sc.tyro.core.component.Radio)
        free.should { be unchecked }
        check free
        free.should { be checked }
        group.should { have value('free') }
        findByLabel('Enterprise', sc.tyro.core.component.Radio).should { be disabled }
        assert findAll(sc.tyro.core.component.Radio).size() == 3
    }
}
```

- [ ] **Step 3: Run test to verify it fails**

Run: `./mvnw test -Dtest=RadioGroupTest`
Expected: FAIL.

- [ ] **Step 4: Implement `Radio.groovy`, `RadioGroup.groovy`, and `SpartanDsl.radioGroup`**

Implement `Radio` (`@CssIdentifier('hlm-radio')`) reading `aria-checked`/`data-state`, `label()`, `valid()`, `errorMessage()`, and `disabled()`. Implement `RadioGroup` (`@CssIdentifier('hlm-radio-group')`) returning `radios()`, `selectedRadio()`, and `value()`.

- [ ] **Step 5: Run test to verify it passes**

Run: `./mvnw test license:check -Dtest=RadioGroupTest`
Expected: PASS.

- [ ] **Step 6: Commit**

```bash
git add src/main/groovy/sc/tyro/bundle/spartan/ src/test/groovy/sc/tyro/bundle/spartan/RadioGroupTest.groovy src/test/webapp/
git commit -m "feat: add Spartan RadioGroup and Radio components"
```

---

### Task 5: `Select` (`hlm-select`, `hlm-option`, `hlm-select-group`) with CDK Overlay Support

**Files:**
- Modify: `src/test/webapp/` (generate Spartan `select` Helm component, add `/select` route & sidebar link with: single select `"Fruit"` with `"Apple"`, `"Banana"`, `"Chef's Special"` (special char), disabled option `"Durian"`; grouped select `"Timezone"`; disabled select `"Locked Select"`; multi-select `"Tags"`)
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/form/Select.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/form/SelectOption.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/form/SelectGroup.groovy`
- Test: `src/test/groovy/sc/tyro/bundle/spartan/SelectTest.groovy`

**Interfaces:**
- Consumes: `sc.tyro.core.component.Dropdown`, `sc.tyro.core.component.Item`, `sc.tyro.core.component.Group`, `sc.tyro.core.support.CustomSelectable`
- Produces:
  - `@CssIdentifier('hlm-select') class Select extends Dropdown` (implements `label()`, `items()`, `item(String)`, `groups()`, `group(String)`, `empty()`, `valid()`, `errorMessage()`, `disabled()`)
  - `@CssIdentifier('hlm-option') class SelectOption extends Item implements CustomSelectable`
  - `@CssIdentifier('hlm-select-group') class SelectGroup extends Group`

- [ ] **Step 1: Add Spartan `select` component and `/select` showcase page**

Generate `select` via `@spartan-ng/cli` and create `/select` page with single select `"Fruit"` (including `"Chef's Special"` and disabled `"Durian"`), grouped select `"Timezone"` (groups `"North America"`, `"Europe"`), disabled select `"Locked Select"`, and multi-select `"Tags"`.

- [ ] **Step 2: Write failing `SelectTest.groovy`**

```groovy
@ExtendWith(SpartanTestExtension)
class SelectTest {
    @BeforeEach void open() { visit "${SpartanTestExtension.BASE_URL}select" }

    @Test void 'select option through CDK overlay, including special chars and groups'() {
        Dropdown fruit = findByLabel('Fruit', Dropdown)
        fruit.should { be visible; be empty }
        on fruit select 'Apple'
        fruit.should { have selectedItem('Apple') }
        on fruit select "Chef's Special"
        fruit.should { have selectedItem("Chef's Special") }
        fruit.item('Durian').should { be disabled }

        Dropdown tz = findByLabel('Timezone', Dropdown)
        tz.should { have groups('North America', 'Europe') }
        findByLabel('Locked Select', Dropdown).should { be disabled }
    }
}
```

- [ ] **Step 3: Run test to verify it fails**

Run: `./mvnw test -Dtest=SelectTest`
Expected: FAIL.

- [ ] **Step 4: Implement `Select.groovy`, `SelectOption.groovy`, and `SelectGroup.groovy`**

Inspect the live CDK overlay structure rendered by `hlm-select` (trigger button `aria-controls` / `aria-expanded` / `data-state`, `.cdk-overlay-container` listbox pane, `hlm-option` `aria-selected` / `data-disabled`, `hlm-select-group` label). Implement `Select.items()` / `item(String)` / `groups()` to open the overlay if closed (or locate the active overlay linked via `aria-controls`), query options scoped strictly to that overlay pane, and implement `SelectOption.selectSelf()` via `CustomSelectable` so clicking selects cleanly in both Chrome and Firefox without OS-modifier issues.

- [ ] **Step 5: Run test to verify it passes**

Run: `./mvnw test license:check -Dtest=SelectTest`
Expected: PASS.

- [ ] **Step 6: Commit**

```bash
git add src/main/groovy/sc/tyro/bundle/spartan/component/form/Select*.groovy src/test/groovy/sc/tyro/bundle/spartan/SelectTest.groovy src/test/webapp/
git commit -m "feat: add Spartan Select component with CDK overlay support"
```

---

### Task 6: `Slider` (`hlm-slider`)

**Files:**
- Modify: `src/test/webapp/` (generate Spartan `slider` Helm component, add `/slider` route & sidebar link with `"Volume"` `min=0, max=100, step=5, value=50` and disabled `"Locked Level"`)
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/form/Slider.groovy`
- Test: `src/test/groovy/sc/tyro/bundle/spartan/SliderTest.groovy`

**Interfaces:**
- Consumes: `sc.tyro.core.component.field.RangeField` (`value()`, `value(Object)`, `minimum()`, `maximum()`, `step()`, `inRange()`, `label()`, `clear()`, `empty()`, `focused()`, `readOnly()`, `required()`, `valid()`, `errorMessage()`, `placeholder()`)
- Produces: `@CssIdentifier('hlm-slider') class Slider extends RangeField`

- [ ] **Step 1: Add Spartan `slider` component and `/slider` showcase page**

Generate `slider` via `@spartan-ng/cli` and create `/slider` page with `"Volume"` (`min=0, max=100, step=5, initial=50`) displaying its current bound value, plus disabled `"Locked Level"`.

- [ ] **Step 2: Write failing `SliderTest.groovy`**

```groovy
@ExtendWith(SpartanTestExtension)
class SliderTest {
    @BeforeEach void open() { visit "${SpartanTestExtension.BASE_URL}slider" }

    @Test void 'read bounds and update slider value via Tyro DSL'() {
        RangeField volume = findByLabel('Volume', RangeField)
        volume.should {
            be visible
            have value(50)
            have minimum(0)
            have maximum(100)
            have step(5)
            be inRange
        }
        enter 75 into volume
        volume.should { have value(75) }
        findByLabel('Locked Level', RangeField).should { be disabled }
    }
}
```

- [ ] **Step 3: Run test to verify it fails**

Run: `./mvnw test -Dtest=SliderTest`
Expected: FAIL.

- [ ] **Step 4: Implement `Slider.groovy`**

Inspect the live DOM of `hlm-slider` (thumb `role="slider"`, `aria-valuenow`, `aria-valuemin`, `aria-valuemax`, step attribute/input). Implement `value()`, `minimum()`, `maximum()`, `step()`, `inRange()`, `label()`, `disabled()`, and `value(Object)` (updating the slider via keyboard arrow steps or native input/event dispatch so Angular signals update reactively).

- [ ] **Step 5: Run test to verify it passes**

Run: `./mvnw test license:check -Dtest=SliderTest`
Expected: PASS.

- [ ] **Step 6: Commit**

```bash
git add src/main/groovy/sc/tyro/bundle/spartan/component/form/Slider.groovy src/test/groovy/sc/tyro/bundle/spartan/SliderTest.groovy src/test/webapp/
git commit -m "feat: add Spartan Slider component and showcase tests"
```

---

### Task 7: `Toggle` & `ToggleGroup` (`[hlmToggle]`, `hlm-toggle-group`)

**Files:**
- Modify: `src/test/webapp/` (generate Spartan `toggle` and `toggle-group` Helm components, add `/toggle` route & sidebar link with standalone `"Bold"` toggle, disabled `"Disabled Toggle"`, single-select `hlm-toggle-group` `"Alignment"` with `"Left"`, `"Center"`, `"Right"`, and multi-select `hlm-toggle-group` `"Formatting"`)
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/form/Toggle.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/form/ToggleGroup.groovy`
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/form/ToggleGroupItem.groovy`
- Modify: `src/main/groovy/sc/tyro/bundle/spartan/SpartanDsl.groovy` (add `toggle(String)` and `toggleGroup(String)` factories)
- Test: `src/test/groovy/sc/tyro/bundle/spartan/ToggleTest.groovy`

**Interfaces:**
- Consumes: `sc.tyro.core.support.state.SwitchSupport`, `Switchable`, `UnSwitchable`, `TextSupport`, `ItemSupport`, `Selectable`, `UnSelectable`, `CustomSelectable`
- Produces:
  - `@CssIdentifier('[hlmToggle]') class Toggle extends Component implements TextSupport, SwitchSupport, Switchable, UnSwitchable`
  - `@CssIdentifier('hlm-toggle-group') class ToggleGroup extends Component implements ItemSupport, Selectable, UnSelectable`
  - `@CssIdentifier('[hlmToggleGroupItem]') class ToggleGroupItem extends Item implements CustomSelectable`
  - `SpartanDsl.toggle(String text) : Toggle`, `SpartanDsl.toggleGroup(String selectorOrLabel) : ToggleGroup`

- [ ] **Step 1: Add Spartan `toggle` and `toggle-group` components and `/toggle` showcase page**

Generate `toggle` and `toggle-group` via `@spartan-ng/cli` and create `/toggle` page with standalone `"Bold"`, disabled `"Disabled Toggle"`, single-select `#alignment-group` (`"Left"`, `"Center"`, `"Right"`), and multi-select `#formatting-group` (`"Bold"`, `"Italic"`, `"Underline"`).

- [ ] **Step 2: Write failing `ToggleTest.groovy`**

```groovy
@ExtendWith(SpartanTestExtension)
class ToggleTest {
    @BeforeEach void open() { visit "${SpartanTestExtension.BASE_URL}toggle" }

    @Test void 'toggle standalone button and toggle group items'() {
        Toggle bold = toggle('Bold')
        bold.should { be visible; be off }
        switchOn bold
        bold.should { be on }
        switchOff bold
        bold.should { be off }
        toggle('Disabled Toggle').should { be disabled }

        ToggleGroup alignment = $('#alignment-group') as ToggleGroup
        on alignment select 'Center'
        alignment.should { have selectedItem('Center') }
        on alignment select 'Right'
        alignment.should { have selectedItem('Right') }
    }
}
```

- [ ] **Step 3: Run test to verify it fails**

Run: `./mvnw test -Dtest=ToggleTest`
Expected: FAIL.

- [ ] **Step 4: Implement `Toggle.groovy`, `ToggleGroup.groovy`, `ToggleGroupItem.groovy`, and `SpartanDsl` factories**

Verify exact host attributes on Spartan 1.x `toggle` and `toggle-group` (`data-state="on"|"off"`, `aria-pressed`, `data-disabled`), implement `on()` / `selected()`, `items()`, `item(String)`, and `selectSelf()` (clicking the item directly without OS modifier).

- [ ] **Step 5: Run test to verify it passes**

Run: `./mvnw test license:check -Dtest=ToggleTest`
Expected: PASS.

- [ ] **Step 6: Commit**

```bash
git add src/main/groovy/sc/tyro/bundle/spartan/ src/test/groovy/sc/tyro/bundle/spartan/ToggleTest.groovy src/test/webapp/
git commit -m "feat: add Spartan Toggle and ToggleGroup components"
```

---

### Task 8: `InputOtp` (`hlm-input-otp`)

**Files:**
- Modify: `src/test/webapp/` (generate Spartan `input-otp` Helm component, add `/input-otp` route & sidebar link with 6-digit `"Verification Code"` OTP input and disabled `"Locked OTP"`)
- Create: `src/main/groovy/sc/tyro/bundle/spartan/component/form/InputOtp.groovy`
- Modify: `src/main/groovy/sc/tyro/bundle/spartan/SpartanDsl.groovy` (add `inputOtp(...)` factory)
- Test: `src/test/groovy/sc/tyro/bundle/spartan/InputOtpTest.groovy`

**Interfaces:**
- Consumes: `sc.tyro.core.support.property.ValueSupport`, `LengthSupport`, `Clearable`, `EmptySupport`
- Produces:
  - `@CssIdentifier('hlm-input-otp') class InputOtp extends Component implements ValueSupport, LengthSupport, Clearable, EmptySupport` with `void value(Object value)`
  - `SpartanDsl.inputOtp(String selectorOrId)`

- [ ] **Step 1: Add Spartan `input-otp` component and `/input-otp` showcase page**

Generate `input-otp` via `@spartan-ng/cli` and create `/input-otp` page with `#otp-code` (maxLength 6) and `#otp-disabled` (disabled).

- [ ] **Step 2: Write failing `InputOtpTest.groovy`**

```groovy
@ExtendWith(SpartanTestExtension)
class InputOtpTest {
    @BeforeEach void open() { visit "${SpartanTestExtension.BASE_URL}input-otp" }

    @Test void 'enter, assert, and clear OTP code'() {
        InputOtp otp = $('#otp-code') as InputOtp
        otp.should { be visible; be empty; have length(6) }
        otp.value('123456')
        otp.should { be filled; have value('123456') }
        clear otp
        otp.should { be empty }
        ($('#otp-disabled') as InputOtp).should { be disabled }
    }
}
```

- [ ] **Step 3: Run test to verify it fails**

Run: `./mvnw test -Dtest=InputOtpTest`
Expected: FAIL.

- [ ] **Step 4: Implement `InputOtp.groovy` and `SpartanDsl.inputOtp`**

Inspect the live DOM of `hlm-input-otp` (underlying `<input>` inside `brn-input-otp`, `maxlength`, `disabled`, slot count). Implement `value()`, `value(Object)`, `length()`, `clear()`, `empty()`, and `disabled()`.

- [ ] **Step 5: Run test to verify it passes**

Run: `./mvnw test license:check -Dtest=InputOtpTest`
Expected: PASS.

- [ ] **Step 6: Commit**

```bash
git add src/main/groovy/sc/tyro/bundle/spartan/ src/test/groovy/sc/tyro/bundle/spartan/InputOtpTest.groovy src/test/webapp/
git commit -m "feat: add Spartan InputOtp component and showcase tests"
```

---

### Task 9: Full Wave 1 Verification & Documentation

**Files:**
- Modify: `README.md` (document usage of `SpartanBundle`, `SpartanDsl`, Wave 1 supported components, and running tests locally including `-Dskip.frontend=true`)

**Interfaces:**
- Consumes: All Wave 1 components, `SpartanBundle`, `SpartanDsl`, `SpartanTestExtension`, Angular showcase app
- Produces: Verified green `./mvnw clean package` build with Chrome & Firefox, clean CodeNarc, Apache 2.0 license compliance, and JaCoCo report

- [ ] **Step 1: Run full Maven package build under Chrome**

Run: `./mvnw clean package`
Expected: Frontend builds cleanly, all Wave 1 tests PASS in Chrome, `license:check` PASSES, `codenarc` PASSES, JaCoCo report generated.

- [ ] **Step 2: Run full Maven test suite under Firefox (if Firefox/Docker available)**

Run: `browser=firefox ./mvnw test -Dskip.frontend=true`
Expected: All Wave 1 tests PASS in Firefox.

- [ ] **Step 3: Update `README.md` with Wave 1 usage and development commands**

Document Maven dependency, `SpartanBundle.init(webDriver)`, `import static sc.tyro.bundle.spartan.SpartanDsl.*`, Wave 1 component list, and `./mvnw clean package` / `-Dskip.frontend=true` dev workflow.

- [ ] **Step 4: Commit**

```bash
git add README.md
git commit -m "docs: document Wave 1 spartan1-bundle usage and test workflow"
```
