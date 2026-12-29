import { Component } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';

export interface NavItem {
  label: string;
  path: string;
}

@Component({
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly navItems: NavItem[] = [
    { label: 'Native HTML5', path: '/native' },
    { label: 'Checkbox', path: '/checkbox' },
    { label: 'Switch', path: '/switch' },
    { label: 'Radio Group', path: '/radio-group' },
    { label: 'Select', path: '/select' },
    { label: 'Slider', path: '/slider' },
    { label: 'Toggle', path: '/toggle' },
    { label: 'Input OTP', path: '/input-otp' },
    { label: 'Accordion', path: '/accordion' },
    { label: 'Collapsible', path: '/collapsible' },
    { label: 'Tabs', path: '/tabs' },
    { label: 'Dialog', path: '/dialog' },
    { label: 'Alert Dialog', path: '/alert-dialog' },
    { label: 'Sheet', path: '/sheet' },
    { label: 'Drawer', path: '/drawer' },
    { label: 'Popover', path: '/popover' },
    { label: 'Hover Card', path: '/hover-card' },
    { label: 'Tooltip', path: '/tooltip' },
    { label: 'Dropdown Menu', path: '/dropdown-menu' },
    { label: 'Context Menu', path: '/context-menu' },
    { label: 'Menubar', path: '/menubar' },
    { label: 'Navigation Menu', path: '/navigation-menu' },
    { label: 'Command', path: '/command' },
    { label: 'Progress', path: '/progress' },
    { label: 'Alert', path: '/alert' },
    { label: 'Badge', path: '/badge' },
    { label: 'Spinner', path: '/spinner' },
    { label: 'Empty', path: '/empty' },
    { label: 'Card', path: '/card' },
    { label: 'Avatar', path: '/avatar' },
    { label: 'Field', path: '/field' },
    { label: 'Sonner', path: '/sonner' },
    { label: 'Breadcrumb', path: '/breadcrumb' },
    { label: 'Pagination', path: '/pagination' },
    { label: 'Sidebar', path: '/sidebar' },
    { label: 'Carousel', path: '/carousel' },
    { label: 'Autocomplete', path: '/autocomplete' },
    { label: 'Combobox', path: '/combobox' },
    { label: 'Calendar', path: '/calendar' },
    { label: 'Date Picker', path: '/date-picker' },
  ];
}
