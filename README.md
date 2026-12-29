# Spartan UI Bundle (`spartan1-bundle`)

Tyro component bundle for the [Spartan UI 1.x](https://spartan.ng/components/) Angular design system, built on top of `sc.tyro:tyro-web`.

## Usage

### Maven Dependency

```xml
<dependency>
    <groupId>sc.tyro</groupId>
    <artifactId>spartan1-bundle</artifactId>
    <version>0.1.0-SNAPSHOT</version>
</dependency>
```

### Initializing Tyro

```groovy
import sc.tyro.bundle.spartan.SpartanBundle
import static sc.tyro.core.Tyro.*
import static sc.tyro.bundle.spartan.SpartanDsl.*

SpartanBundle.init(webDriver)

check checkbox('Subscribe to newsletter')
switchOn findByLabel('Airplane Mode', Switch, null)
on dropdown('Fruit') select 'Apple'
```

## Supported Components

Native HTML5 wrappers (`hlmBtn`, `hlmInput`, `hlmLabel`, `hlmNativeSelect`, `hlmTable`, `hlmKbd`) work directly through `tyro-web`.

### Wave 1 — Form Controls

| Spartan Component | Tyro Class | Base / Capabilities |
|---|---|---|
| `hlm-checkbox` | `sc.tyro.bundle.spartan.component.form.CheckBox` | `sc.tyro.core.component.CheckBox` |
| `hlm-switch` | `sc.tyro.bundle.spartan.component.form.Switch` | `sc.tyro.core.component.Switch` |
| `hlm-radio-group` / `hlm-radio` | `RadioGroup`, `Radio` | `ValueSupport`, `sc.tyro.core.component.Radio` |
| `hlm-select` / `hlm-select-item` / `hlm-select-group` | `Select`, `SelectOption`, `SelectGroup` | `Dropdown`, `Item`, `Group` (CDK overlay support) |
| `hlm-slider` | `Slider` | `RangeField` |
| `button[hlmToggle]` / `hlm-toggle-group` | `Toggle`, `ToggleGroup`, `ToggleGroupItem` | `SwitchSupport`, `ItemSupport`, `Selectable`, `UnSelectable` |
| `hlm-input-otp` | `InputOtp` | `ValueSupport`, `LengthSupport`, `Clearable`, `EmptySupport` |

### Wave 2 — Disclosure, Overlays & Menus

| Spartan Component | Tyro Class | Base / Capabilities |
|---|---|---|
| `hlm-accordion` / `hlm-accordion-item` | `Accordion`, `AccordionItem` | `CollapseSupport`, `TitleSupport`, `TextSupport` |
| `hlm-collapsible` | `Collapsible` | `CollapseSupport`, `TextSupport` |
| `hlm-tabs` / `[hlmTabsTrigger]` | `Tabs`, `Tab` | `ItemSupport`, `Selectable`, `TextSupport`, `CustomSelectable` |
| `hlm-dialog-content` | `Dialog` | `TitleSupport`, `TextSupport`, `close()` |
| `hlm-alert-dialog-content` | `AlertDialog` | `TitleSupport`, `TextSupport`, `cancel()`, `confirm()` |
| `hlm-sheet-content` | `Sheet` | `TitleSupport`, `TextSupport`, `close()` |
| `hlm-drawer-content` | `Drawer` | `TitleSupport`, `TextSupport`, `close()` |
| `hlm-popover-content` | `Popover` | `TextSupport` |
| `hlm-hover-card-content` | `HoverCard` | `TextSupport` |
| `[hlmTooltip]` | `Tooltip` | `TextSupport` |
| `hlm-dropdown-menu` / `[hlmDropdownMenuItem]` | `DropdownMenu`, `MenuItem` | `ItemSupport`, `Selectable`, `CustomSelectable` |
| `[hlmContextMenuTrigger]` | `ContextMenu` | `DropdownMenu` (opened via `rightClickOn`) |
| `hlm-menubar` | `Menubar` | `triggers()`, `open(String)` |
| `nav[hlmNavigationMenu]` | `NavigationMenu` | `triggers()`, `open(String)`, `link(String)` |
| `hlm-command` / `hlm-command-group` / `[hlmCommandItem]` | `Command`, `CommandGroup`, `CommandItem` | `ItemSupport`, `GroupSupport`, `Selectable`, `EmptySupport`, `search(String)` |

```groovy
clickOn button('Edit Profile')
def d = dialog()
d.should {
    be visible
    have title('Edit Profile')
}
close d
d.should { be hidden }

def cmd = command('#app-command')
cmd.search('Calc')
on cmd select 'Calculator'
```

## Development & Testing

The repository includes an Angular + Spartan UI 1.x showcase application under `src/test/webapp/` built automatically during Maven's `generate-test-resources` phase and served via Javalin for Chrome/Firefox integration tests.

- **Full clean build (Angular showcase + all tests + license check + CodeNarc + JaCoCo):**
  ```bash
  ./mvnw clean package
  ```
- **Fast Groovy-only test iteration (skipping Angular rebuild):**
  ```bash
  ./mvnw test -Dskip.frontend=true
  ```
- **Run under Firefox:**
  ```bash
  browser=firefox ./mvnw test -Dskip.frontend=true
  ```
