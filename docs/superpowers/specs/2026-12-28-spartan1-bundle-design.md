# Spartan UI Bundle (`spartan1-bundle`) Design

**Date:** 2026-12-28  
**Repository:** `Tyro-sc/spartan1-bundle` (`sc.tyro:spartan1-bundle`)  
**Base Dependencies:** `sc.tyro:tyro-web:1.8.0` (and transitively `sc.tyro:tyro-core`), Groovy 6.0.2, Java 17

---

## 1. Intent & Why

`spartan1-bundle` is a reusable Tyro component bundle targeting the **Spartan UI 1.x** (`https://spartan.ng/components/`) Angular design system.

Its purpose is to let functional UI tests written with Tyro's Groovy DSL interact with and assert on Spartan UI components using high-level, business-oriented semantics — without coupling tests to Angular internals, CDK overlays, or Tailwind CSS utility classes.

To prove and continuously validate the bundle's DSL against real browser behavior (mirroring `tyro-web`), the repository also includes a self-contained **Spartan Angular showcase test application**: a left sidebar navigation menu listing each supported component, routing to a main content view with interactive component samples, driven end-to-end by Tyro tests in Chrome and Firefox.

---

## 2. Goals, Non-Goals & Anti-Goals

### Goals
- Provide a drop-in bundle initializer (`SpartanBundle.init(webDriver)`) built on `tyro-web`'s `WebBundle.init(webDriver)` that registers Spartan components alongside Tyro's HTML5 bundle.
- Model **visible Spartan Helm (`hlm-*`) components** that add custom DOM structure, ARIA semantics, or interaction behavior beyond native HTML5.
- Reuse `tyro-core` semantic abstractions (`CheckBox`, `Switch`, `Radio`, `Dropdown`, `ListBox`, `ComboBox`, `RangeField`, `ProgressBar`, `DataGrid`, etc.) and support interfaces (`CheckSupport`, `SwitchSupport`, `CollapseSupport`, `SelectSupport`, `ItemSupport`, `TextSupport`, `TitleSupport`, `ValueSupport`, etc.) wherever they fit so standard `Tyro.*` actions and matchers work out of the box.
- Provide a dedicated `SpartanDsl` static facade for Spartan-specific component factories and custom matchers not already in `sc.tyro.core.Tyro`.
- Ship a real Angular + Spartan UI 1.x showcase app inside the test suite (left sidebar menu → component sample pages) served by Javalin and tested via WebDriverManager (Chrome & Firefox) during `./mvnw clean package`.

### Non-Goals
- **1-to-1 native HTML5 wrappers:** Spartan directives/components that merely style a single native HTML5 element without introducing a custom composite widget are **not** re-implemented in `spartan1-bundle` because `tyro-web`'s HTML5 bundle already supports them:
  - `Button` (`<button hlmBtn>`)
  - `Input` (`<input hlmInput>`)
  - `Textarea` (`<textarea hlmInput>`)
  - `Label` (`<label hlmLabel>`)
  - `Native Select` (`<select hlmNativeSelect>`)
  - `Table` (`<table hlmTable>`)
  - `Kbd` (`<kbd hlmKbd>`)
  - `Separator` (`<hr>` / purely decorative divider)
- **Purely layout, non-semantic, or canvas/third-party primitives:** `Aspect Ratio`, `Scroll Area`, `Resizable`, `Skeleton`, `Chart`.
- **Specialized AI/chat blocks (deferred out of initial scope):** `Attachment`, `Bubble`, `Code Block`, `Marker`, `Message`, `Message Scroller`, `Questionnaire`, `Trace` (can be added in a later wave if needed).
- **Modifying `tyro-core` or `tyro-web`:** `spartan1-bundle` builds purely on top of the published `tyro-web:1.8.0` extension API.

### Anti-Goals (What Would Make This Fail)
- **Brittle Tailwind class selectors:** Never select or inspect Spartan components by Tailwind utility classes (e.g., `.bg-primary`, `.rounded-md`, `.px-4`). Helm templates are copy-pasted and customized by teams; selectors must anchor on `hlm-*` host tags, `data-slot`, `role`, and Brain's ARIA / `data-state` / `data-disabled` / `data-invalid` contracts.
- **Duplicate DOM matches with HTML5 bundle:** When a Spartan component wraps a hidden native `<input>` (e.g., inside `hlm-checkbox`, `hlm-switch`, or `hlm-radio`), generic `tyro-core` lookups (like `findAll(CheckBox)`) must not break or double-match unexpectedly. Each component must verify its exact rendered DOM in the real Angular app and handle coexistence with `tyro-web`'s HTML5 bundle cleanly.
- **Static fake HTML fixtures:** Testing against hand-written static HTML pretending to be Spartan would hide real Angular CDK overlay portals, focus traps, animations, and Brain state transitions. All integration tests must run against the real compiled Angular + Spartan UI app.

---

## 3. Constraints

- **Java 17 & Groovy 6.0.2:** Must match `spartan1-bundle/pom.xml` (`maven.compiler.source=17`, Liberica JDK 17 in GitHub Actions).
- **Quality gates in `pom.xml`:**
  - `license-maven-plugin` enforces Apache 2.0 headers (`owner=Ovea`, `email=d.avenante@gmail.com`) on all Groovy/Java source files. Non-Java/Groovy directories (`src/test/webapp/**`, `docs/**`) must be excluded in `license-maven-plugin`.
  - `codenarc-maven-plugin` runs during `prepare-package`.
  - `jacoco-maven-plugin` collects test coverage reports.
  - CI runs `./mvnw clean package` in both `.github/workflows/chrome.yml` and `.github/workflows/firefox.yml` using Dockerized browsers via WebDriverManager (`CI=true`).
- **Tyro extension mechanics:**
  - Every concrete component class must declare `@CssIdentifier('...')` directly on the class (not only inherited), because `SeleniumProvider.findSelectorsFor` inspects `declaredAnnotations`.
  - Every component must have a public no-arg constructor.
  - Every custom `StateMatcher` must have a public no-arg constructor and pass its concrete `Class<S>` to `super(expectedType)`.
  - Matchers must remain stateless for `Wait.waitUntil` retries.

---

## 4. Approaches Considered

### Approach A — Single-Module Maven + Automated Angular Build (Selected)
Keep the existing single-module `pom.xml`. Store the Angular + Spartan UI showcase app in `src/test/webapp/` and build it automatically during Maven's `generate-test-resources` phase using `frontend-maven-plugin` (installing pinned Node/npm and running `npm ci && npm run build`) into `target/test-classes/webapp`. `SpartanTestExtension` serves `/webapp` from the classpath via Javalin with SPA fallback, matching `TyroWebTestExtension`.
- **Trade-offs:** First build downloads Node and installs npm dependencies (~30–60s), cached on subsequent runs. Keeps git clean of compiled JS/CSS bundles, guarantees CI (`./mvnw clean package`) always builds and tests the real Spartan app with zero CI workflow modifications, and preserves the single-artifact release structure.

### Approach B — Single-Module Maven + Pre-Built Angular Dist Committed to Git
Keep Angular source in a folder and commit compiled `dist/` assets under `src/test/resources/webapp`.
- **Trade-offs:** Zero Node overhead in Maven/CI, but pollutes git diffs with minified JS/CSS and risks silent drift between Angular source and committed test assets.

### Approach C — Multi-Module Maven (`bundle` + `showcase-it`)
Split `spartan1-bundle` into a parent POM with separate library and integration-test modules.
- **Trade-offs:** Strict separation of build concerns, but adds unnecessary Maven/release-please/JaCoCo complexity for a single bundle artifact.

**Decision:** **Approach A** was selected by the user.

---

## 5. Architecture & Design

### 5.1 Package & Directory Layout

```text
spartan1-bundle/
├── pom.xml                                  # Single-module Maven + frontend-maven-plugin
├── src/
│   ├── main/groovy/sc/tyro/bundle/spartan/
│   │   ├── SpartanBundle.groovy             # Bundle initializer wrapping WebBundle.init
│   │   ├── SpartanDsl.groovy                # Static DSL facade for Spartan-specific factories & matchers
│   │   ├── component/                       # Concrete @CssIdentifier Spartan components
│   │   │   ├── form/                        # Checkbox, Switch, RadioGroup, Radio, Select, Slider, Toggle, ToggleGroup, InputOtp, ...
│   │   │   ├── overlay/                     # Dialog, AlertDialog, Sheet, Drawer, Popover, HoverCard, Tooltip, DropdownMenu, ContextMenu, ...
│   │   │   ├── disclosure/                  # Accordion, AccordionItem, Collapsible, Tabs, Tab, ...
│   │   │   ├── navigation/                  # Menubar, NavigationMenu, Breadcrumb, Pagination, Sidebar, Command
│   │   │   ├── data/                        # DataTable, Calendar, DatePicker, Combobox, Autocomplete, Carousel
│   │   │   └── feedback/                    # Progress, Sonner/Toast, Alert, Badge, Card, Avatar, Spinner, Empty, Field
│   │   ├── support/                         # Spartan-specific support interfaces (e.g., SeveritySupport / VariantSupport if needed)
│   │   └── matcher/                         # Custom StateMatcher / PropertyMatcher implementations
│   └── test/
│       ├── groovy/sc/tyro/bundle/spartan/
│       │   ├── SpartanTestExtension.groovy  # JUnit 6 extension: Javalin SPA server + WebDriverManager + SpartanBundle.init
│       │   └── ...Test.groovy               # Per-component/category Tyro DSL integration tests + unit tests
│       └── webapp/                          # Real Angular + Spartan UI 1.x showcase app
│           ├── package.json
│           ├── angular.json
│           ├── src/
│           │   ├── app/
│           │   │   ├── app.component.*      # Left sidebar menu + <router-outlet> main content
│           │   │   ├── app.routes.ts        # One route per component sample page
│           │   │   └── pages/               # Dedicated sample page per Spartan component
│           │   └── libs/ui/                 # Generated Spartan Helm (hlm-*) components via @spartan-ng/cli
└── docs/superpowers/specs/                  # Design specs
```

### 5.2 Bundle Initialization (`SpartanBundle`) & Public API (`SpartanDsl`)

```groovy
class SpartanBundle {
    static TyroConfig init(WebDriver webDriver,
                           @DelegatesTo(value = TyroConfig, strategy = Closure.DELEGATE_FIRST) Closure customizer = null) {
        WebBundle.init(webDriver) {
            addPackages 'sc.tyro.bundle.spartan'
            if (customizer != null) {
                apply(customizer)
            }
        }
    }
}
```
- **Package & class naming:** Concrete components live under `sc.tyro.bundle.spartan.component.*` using **unprefixed** semantic names (`CheckBox`, `Switch`, `Radio`, `RadioGroup`, `Select`, `Slider`, `Toggle`, `ToggleGroup`, `InputOtp`, `Accordion`, `Tabs`, `Dialog`, etc.), matching `tyro-web`'s `sc.tyro.bundle.html5.*` convention.
- **Full `SpartanDsl` facade:** `sc.tyro.bundle.spartan.SpartanDsl` mirrors `sc.tyro.core.Tyro` as a static DSL entry point (`import static sc.tyro.bundle.spartan.SpartanDsl.*`), exposing factories for Spartan-specific components (e.g., `accordion(...)`, `tabs(...)`, `dialog(...)`, `toggleGroup(...)`), Spartan action verbs (e.g., `open`, `close`, `dismiss`), and any Spartan-specific matchers.
- **Overlay model:** Trigger + overlay widgets (`Dialog`, `AlertDialog`, `Sheet`, `Drawer`, `Popover`, `HoverCard`, `Tooltip`, `DropdownMenu`, `ContextMenu`) model the **active overlay content** directly (since Angular CDK portals overlays into `.cdk-overlay-container` detached from the trigger). Tests open them by clicking/hovering the trigger via standard `Tyro.*` actions and then interact with / assert on the overlay component.
- **Variant / Severity modeling *(Designer Call)*:** Only model `VariantSupport` / `SeveritySupport` where Spartan exposes a semantic DOM attribute (such as `data-variant` or `role="alert"` on `Alert`); never infer visual variants from Tailwind classes.
- Registers both `sc.tyro.bundle` (HTML5) and `sc.tyro.bundle.spartan` — note that `WebBundle.init(webDriver)` already calls `scan 'sc.tyro.bundle'`, which automatically discovers `sc.tyro.bundle.spartan.*`. `SpartanBundle.init` remains a clean entry point (and extension point if `SpartanSeleniumProvider` or registered JS helpers are needed) while keeping plain `WebBundle.init(webDriver)` working out of the box too.
- Allows callers to customize `waitUntil` or add application-specific domain component packages in the closure.

### 5.3 Selector & DOM Contract Strategy

1. **Primary identification (`@CssIdentifier`):** Anchor on Spartan Helm host elements (`hlm-checkbox`, `hlm-switch`, `hlm-select`, `hlm-accordion`, `hlm-tabs`, `hlm-dialog-content`, etc.) or semantic `data-slot` / ARIA role attributes where Helm uses an attribute directive rather than a custom element (e.g., `[hlmBadge]`, `[hlmAlert]`, `[hlmToggle]`).
2. **State & property queries:** Read state from Spartan Brain's semantic contract:
   - `data-state` (`open`/`closed`, `checked`/`unchecked`, `on`/`off`, `active`/`inactive`)
   - `aria-checked`, `aria-expanded`, `aria-selected`, `aria-pressed`, `aria-disabled`, `aria-invalid`, `aria-valuenow`/`min`/`max`
   - `data-disabled`, `data-invalid`
3. **Angular CDK Overlay handling:** Overlay-based components locate active overlay content inside `.cdk-overlay-container` using `aria-controls` / `aria-owns` / `aria-describedby` or active overlay pane selectors (`[data-state="open"]`, `role="dialog"`, `role="listbox"`, `role="menu"`).
4. **Coexistence with HTML5 bundle *(Designer Call)*:** During Wave 1, inspect the live DOM of `hlm-checkbox`, `hlm-switch`, and `hlm-radio` in the real Angular app. If Spartan Brain renders an internal hidden native `<input>` that causes `tyro-web`'s `SeleniumProvider.findAll(...)` to return duplicate HTML5 + Spartan matches for the same control, `SpartanBundle` will plug in a thin `SpartanSeleniumProvider extends SeleniumProvider` that filters out hidden HTML5 matches nested inside `hlm-*` hosts (preserving mixed native + Spartan forms without modifying `tyro-web`). If Spartan 1.x Brain does not trigger HTML5 duplicates, plain `SeleniumProvider` is used as-is.

### 5.4 Phased Component Scope (3 Waves — Wave 1 Planned First)

Implementation is organized into 3 incremental waves, each delivering **Spartan components + Angular showcase sample pages + Chrome/Firefox Tyro integration tests**. **The initial implementation plan covers Wave 1 only**, validating the Maven/Angular build, Javalin/WebDriverManager harness, and Spartan 1.x DOM patterns before Waves 2 and 3 are planned.

#### Wave 1 — Foundation & Core Form/Selection Controls *(In Initial Plan)*
- **Infrastructure:**
  - `pom.xml` updated with `frontend-maven-plugin` (building `src/test/webapp` → `target/test-classes/webapp`) and `license-maven-plugin` exclusions for `src/test/webapp/**` and `docs/**`.
  - Angular + Tailwind CSS v4 + `@spartan-ng/brain` + `@spartan-ng/cli` showcase app shell with left sidebar navigation menu and routed main content area.
  - `SpartanBundle`, `SpartanDsl`, and `SpartanTestExtension` (Javalin with SPA fallback for Angular routes + WebDriverManager Chrome/Firefox).
  - Native HTML5 wrapper verification page (`hlmBtn`, `hlmInput`, `hlmLabel`, `hlmTable`) confirming `tyro-web` works out of the box.
- **Components (7 controls):**
  - `CheckBox` (`hlm-checkbox`) → extends `sc.tyro.core.component.CheckBox`
  - `Switch` (`hlm-switch`) → extends `sc.tyro.core.component.Switch`
  - `RadioGroup` (`hlm-radio-group`) & `Radio` (`hlm-radio`) → `Radio` extends `sc.tyro.core.component.Radio`
  - `Select` (`hlm-select` + `hlm-option` + `hlm-select-group`) → extends `sc.tyro.core.component.Dropdown` (with single & multi-select support)
  - `Slider` (`hlm-slider`) → extends `sc.tyro.core.component.field.RangeField` (or implements `ValueSupport`, `MinimumSupport`, `MaximumSupport`, `StepSupport`)
  - `Toggle` (`[hlmToggle]`) & `ToggleGroup` (`hlm-toggle-group`) → implements `SwitchSupport`/`SelectSupport`, `ItemSupport`, `Selectable`, `UnSelectable`
  - `InputOtp` (`hlm-input-otp`) → implements `ValueSupport`, `LengthSupport`, `Clearable`

#### Wave 2 — Disclosure, Overlays & Menus *(Planned after Wave 1)*
- **Disclosure & Tabs:** `Accordion` (`hlm-accordion` / `hlm-accordion-item` with `CollapseSupport`), `Collapsible` (`hlm-collapsible` with `CollapseSupport`), `Tabs` (`hlm-tabs` with `ItemSupport`, `Selectable`, active panel lookup).
- **Modals & Drawers:** `Dialog`, `AlertDialog`, `Sheet`, `Drawer`.
- **Floating Overlays:** `Popover`, `HoverCard`, `Tooltip`.
- **Menus & Command:** `DropdownMenu`, `ContextMenu`, `Menubar`, `NavigationMenu`, `Command`.

#### Wave 3 — Advanced Inputs, Data Display & Feedback *(Planned after Wave 2)*
- **Advanced Selection & Date:** `Autocomplete`, `Combobox`, `Calendar`, `DatePicker`.
- **Navigation & Media:** `Pagination`, `Breadcrumb`, `Sidebar`, `Carousel`.
- **Feedback & Containers:** `Progress` (extending `ProgressBar`), `Sonner` / `Toast`, `Alert`, `Badge`, `Card`, `Avatar`, `Spinner`.
- **TBD (Deferred until Wave 3 planning):** `DataTable`, `Field`, `InputGroup`, `ButtonGroup`, `Item`, `Empty` — decision deferred until Wave 3.

### 5.5 Showcase App & Test Harness (`SpartanTestExtension`)

- **Angular Showcase App (`src/test/webapp`):**
  - Left sidebar navigation listing every implemented component grouped by category (or flat alphabetical list matching `spartan.ng/components`), clicking an item navigates to `/<component>` and renders its sample page in the main content area.
  - Each sample page includes realistic states needed to validate the full Tyro DSL: default, disabled, pre-checked/selected, invalid/error, required, multiple instances, and an output/status indicator where useful so tests verify real user interaction effects.
  - Also includes a "Native HTML5 Wrappers" verification page (e.g., `hlmBtn`, `hlmInput`, `hlmTable`) to prove that `tyro-web`'s HTML5 components work seamlessly on Spartan-styled native elements without custom Spartan wrapper classes.
- **Test Extension (`SpartanTestExtension`):**
  - Mirrors `tyro-web`'s `TyroWebTestExtension`: starts Javalin on port `0` serving `/webapp` from classpath with `spaRoot` fallback to `/webapp/index.html`, resolves host IP for Dockerized browsers, launches Chrome/Firefox via WebDriverManager (`browserInDocker()` when `CI=true`), and calls `SpartanBundle.init(webDriver)`.
  - Uses explicit `assert` / `should { ... }` assertions in all Groovy tests.

---

## 6. Left to the Builder

- Exact Angular & `@spartan-ng/brain` / `@spartan-ng/cli` latest compatible 1.x versions installed when scaffolding `src/test/webapp` (verified via npm / `@spartan-ng/cli`).
- Exact CSS selectors and JS expressions for each component, verified against the live DOM rendered by the installed Spartan 1.x Helm/Brain components (including consulting `@spartan-ng/mcp` or generated Helm templates).
- Exact Maven plugin version pinning (`frontend-maven-plugin`, Node/npm versions) and build caching / skip-flag ergonomics (e.g., optional `-Dskip.frontend=true` for rapid Groovy-only test iteration).
- Internal helper utilities (e.g., shared CDK overlay lookup helpers or ARIA state helpers) to avoid duplication across component classes.
- CodeNarc ruleset adjustments if any Groovy DSL constructs trigger false positives.
