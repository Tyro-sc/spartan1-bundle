import { Component, signal } from '@angular/core';
import { HlmButtonImports } from '@spartan-ng/helm/button';
import { HlmDropdownMenuImports } from '@spartan-ng/helm/dropdown-menu';

@Component({
  selector: 'app-dropdown-menu-page',
  imports: [HlmDropdownMenuImports, HlmButtonImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Dropdown Menu</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm dropdown menu samples.</p>
      </div>

      <button hlmBtn variant="outline" [hlmDropdownMenuTrigger]="menu">Open Menu</button>

      <ng-template #menu>
        <hlm-dropdown-menu>
          <hlm-dropdown-menu-label>My Account</hlm-dropdown-menu-label>
          <hlm-dropdown-menu-separator />
          <hlm-dropdown-menu-group>
            <button hlmDropdownMenuItem (click)="lastAction.set('Profile')">
              Profile
              <span hlmDropdownMenuShortcut>⇧⌘P</span>
            </button>
            <button hlmDropdownMenuItem (click)="lastAction.set('Settings')">Settings</button>
            <button hlmDropdownMenuItem disabled>Billing</button>
          </hlm-dropdown-menu-group>
        </hlm-dropdown-menu>
      </ng-template>

      @if (lastAction()) {
        <p id="dropdown-action" class="text-sm text-muted-foreground">Action: {{ lastAction() }}</p>
      }
    </div>
  `,
})
export class DropdownMenuPage {
  protected readonly lastAction = signal('');
}
