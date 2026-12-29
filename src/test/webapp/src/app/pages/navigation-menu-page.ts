import { Component, signal } from '@angular/core';
import { HlmNavigationMenuImports } from '@spartan-ng/helm/navigation-menu';

@Component({
  selector: 'app-navigation-menu-page',
  imports: [HlmNavigationMenuImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Navigation Menu</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm navigation menu samples.</p>
      </div>

      <nav id="main-nav" hlmNavigationMenu>
        <ul hlmNavigationMenuList>
          <li hlmNavigationMenuItem>
            <button hlmNavigationMenuTrigger>Getting Started</button>
            <hlm-navigation-menu-content *hlmNavigationMenuPortal>
              <div class="grid w-64 gap-2 p-2">
                <a hlmNavigationMenuLink (click)="selected.set('Introduction')">Introduction</a>
                <a hlmNavigationMenuLink (click)="selected.set('Installation')">Installation</a>
              </div>
            </hlm-navigation-menu-content>
          </li>
          <li hlmNavigationMenuItem>
            <a hlmNavigationMenuLink (click)="selected.set('Documentation')">Documentation</a>
          </li>
        </ul>
      </nav>

      @if (selected()) {
        <p id="nav-selected" class="text-sm text-muted-foreground">Selected: {{ selected() }}</p>
      }
    </div>
  `,
})
export class NavigationMenuPage {
  protected readonly selected = signal('');
}
