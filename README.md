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

All concrete components live under `sc.tyro.bundle.spartan.component.*` and work alongside `tyro-web`'s HTML5 bundle.

### Form & Selection Controls (`component.form`, `component.data`)

| Spartan Component | Tyro Class | DSL / Factory | Base / Capabilities |
|---|---|---|---|
| `hlm-checkbox` | `CheckBox` | `Tyro.checkbox(label)` | `sc.tyro.core.component.CheckBox` |
| `hlm-switch` | `Switch` | `Tyro.findByLabel(label, Switch, null)` | `sc.tyro.core.component.Switch` |
| `hlm-radio-group` / `hlm-radio` | `RadioGroup`, `Radio` | `radioGroup(selector)`, `Tyro.radio(label)` | `ValueSupport`, `sc.tyro.core.component.Radio` |
| `hlm-select` / `hlm-select-item` / `hlm-select-group` | `Select`, `SelectOption`, `SelectGroup` | `Tyro.dropdown(label)` | `Dropdown`, `Item`, `Group` (CDK overlay support) |
| `hlm-slider` | `Slider` | `Tyro.field(label, Slider)` | `RangeField` |
| `button[hlmToggle]` / `hlm-toggle-group` | `Toggle`, `ToggleGroup`, `ToggleGroupItem` | `toggle(text)`, `toggleGroup(selector)` | `SwitchSupport`, `ItemSupport`, `Selectable`, `UnSelectable` |
| `hlm-input-otp` | `InputOtp` | `inputOtp(selector)` | `ValueSupport`, `LengthSupport`, `Clearable`, `EmptySupport` |
| `hlm-autocomplete` / `hlm-autocomplete-item` | `Autocomplete`, `AutocompleteItem` | `autocomplete(selector)` | `ItemSupport`, `Selectable`, `ValueSupport`, `search(String)` |
| `hlm-combobox` / `hlm-combobox-item` | `Combobox`, `ComboboxItem` | `combobox(selector)` | `ItemSupport`, `Selectable`, `ValueSupport`, `search(String)` |
| `hlm-calendar` | `Calendar` | `calendar(selector)` | `monthLabel()`, `selectedDay()`, `selectDay(int)`, `nextMonth()`, `previousMonth()` |
| `hlm-date-picker` | `DatePicker` | `datePicker(selector)` | `ValueSupport`, `open()` |

### Disclosure & Tabs (`component.disclosure`)

| Spartan Component | Tyro Class | DSL / Factory | Base / Capabilities |
|---|---|---|---|
| `hlm-accordion` / `hlm-accordion-item` | `Accordion`, `AccordionItem` | `accordion(selector)` | `CollapseSupport`, `TitleSupport`, `TextSupport` |
| `hlm-collapsible` | `Collapsible` | `collapsible(selector)` | `CollapseSupport`, `TextSupport` |
| `hlm-tabs` / `[hlmTabsTrigger]` | `Tabs`, `Tab` | `tabs(selector)` | `ItemSupport`, `Selectable`, `TextSupport`, `CustomSelectable` |

### Overlays & Menus (`component.overlay`)

| Spartan Component | Tyro Class | DSL / Factory | Base / Capabilities |
|---|---|---|---|
| `hlm-dialog-content` | `Dialog` | `dialog()`, `close(dialog)` | `TitleSupport`, `TextSupport`, `close()` |
| `hlm-alert-dialog-content` | `AlertDialog` | `alertDialog()` | `TitleSupport`, `TextSupport`, `cancel()`, `confirm()` |
| `hlm-sheet-content` | `Sheet` | `sheet()`, `close(sheet)` | `TitleSupport`, `TextSupport`, `close()` |
| `hlm-drawer-content` | `Drawer` | `drawer()`, `close(drawer)` | `TitleSupport`, `TextSupport`, `close()` |
| `hlm-popover-content` | `Popover` | `popover()` | `TextSupport` |
| `hlm-hover-card-content` | `HoverCard` | `hoverCard()` | `TextSupport` |
| `[hlmTooltip]` | `Tooltip` | `tooltip()` | `TextSupport` |
| `hlm-dropdown-menu` / `[hlmDropdownMenuItem]` | `DropdownMenu`, `MenuItem` | `dropdownMenu()` | `ItemSupport`, `Selectable`, `CustomSelectable` |
| `[hlmContextMenuTrigger]` | `ContextMenu` | `contextMenu()` | `DropdownMenu` (opened via `rightClickOn`) |

### Navigation & Media (`component.navigation`, `component.data`)

| Spartan Component | Tyro Class | DSL / Factory | Base / Capabilities |
|---|---|---|---|
| `hlm-menubar` | `Menubar` | `menubar(selector)` | `triggers()`, `open(String)` |
| `nav[hlmNavigationMenu]` | `NavigationMenu` | `navigationMenu(selector)` | `triggers()`, `open(String)`, `link(String)` |
| `hlm-command` / `hlm-command-group` / `[hlmCommandItem]` | `Command`, `CommandGroup`, `CommandItem` | `command(selector)` | `ItemSupport`, `GroupSupport`, `Selectable`, `EmptySupport`, `search(String)` |
| `nav[hlmBreadcrumb]` | `Breadcrumb` | `breadcrumb(selector)` | `trail()`, `current()` |
| `nav[hlmPagination]` | `Pagination` | `pagination(selector)` | `ValueSupport`, `currentPage()`, `page(int)`, `next()`, `previous()` |
| `[hlmSidebarWrapper]` / `hlm-sidebar` | `Sidebar` | `sidebar(selector)` | `CollapseSupport`, `toggle()`, `expand()`, `collapse()` |
| `hlm-carousel` | `Carousel` | `carousel(selector)` | `slides()`, `canNext()`, `canPrevious()`, `next()`, `previous()` |

### Feedback & Containers (`component.feedback`)

| Spartan Component | Tyro Class | DSL / Factory | Base / Capabilities |
|---|---|---|---|
| `hlm-progress` | `Progress` | `Tyro.progressBar(label)` | `sc.tyro.core.component.ProgressBar` (`value`, `maximum`, `label`) |
| `[hlmAlert]` | `Alert` | `alert(selector)` | `TitleSupport`, `TextSupport` |
| `[hlmBadge]` | `Badge` | `badge(selector)` | `TextSupport` |
| `hlm-spinner` | `Spinner` | `spinner(selector)` | `Component` |
| `[hlmEmpty]` | `Empty` | `emptyState(selector)` | `TitleSupport`, `TextSupport` |
| `[hlmCard]` | `Card` | `card(selector)` | `TitleSupport`, `TextSupport` |
| `hlm-avatar` | `Avatar` | `avatar(selector)` | `TextSupport`, `imageSource()` |
| `[hlmField]` | `Field` | `formField(selector)` | `LabelSupport`, `TextSupport`, `ValiditySupport` |
| `hlm-toaster` / `[data-sonner-toast]` | `Toast` | `toast()`, `toasts()`, `dismiss(toast)` | `TitleSupport`, `TextSupport`, `dismiss()` |

### Example DSL Usage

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

progressBar('Upload progress').should {
    have value(40)
    have maximum(100)
}

clickOn button('Show Toast')
def t = toast()
t.should { have title('Event has been created') }
dismiss t

def cal = datePicker('#demo-date-picker').open()
cal.selectDay(20)
```

## Components Not Modeled in `spartan1-bundle`

### Native HTML5 Wrappers (Handled Directly by `tyro-web`)

These Spartan Helm directives style a single native HTML5 element without custom composite DOM behavior, so they work out of the box with `sc.tyro:tyro-web` and `sc.tyro.core.Tyro.*`:

| Spartan Component | Native HTML5 Element | `tyro-web` Usage |
|---|---|---|
| `Button` (`[hlmBtn]`) | `<button>` / `<a>` | `button(text)` / `link(text)` |
| `Input` (`[hlmInput]`) | `<input>` | `field(label)` |
| `Textarea` (`[hlmTextarea]` / `[hlmInput]`) | `<textarea>` | `field(label)` |
| `Label` (`[hlmLabel]`) | `<label>` | Automatic label resolution in `Tyro.*` |
| `Native Select` (`[hlmNativeSelect]`) | `<select>` | `dropdown(label)` |
| `Table` / `DataTable` (`[hlmTable]` + TanStack Table) | `<table>` | `dataGrid(title)` / `$('#id') as Table` |
| `Kbd` (`[hlmKbd]`) | `<kbd>` | `Kbd` (`sc.tyro.bundle.html5.Kbd`) |
| `Separator` (`hlm-separator` / `[hlmSeparator]`) | `<hr>` / divider | `Hr` (`sc.tyro.bundle.html5.Hr`) |

### Layout, Visual & Canvas Primitives (Intentionally Excluded)

Purely structural, decorative, or canvas-based Spartan primitives without standalone functional UI test semantics are not modeled:

- `Aspect Ratio`
- `Button Group`
- `Chart`
- `Input Group`
- `Item`
- `Resizable`
- `Scroll Area`
- `Skeleton`
- `Typography`

### Specialized AI / Chat Blocks (Out of Scope)

Spartan's AI/chat block primitives are currently outside the bundle scope:

- `Attachment`
- `Bubble`
- `Code Block`
- `Marker`
- `Message`
- `Message Scroller`
- `Questionnaire`
- `Trace`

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
