import { Component, signal } from '@angular/core';
import { HlmDropdownMenuImports } from '@spartan-ng/helm/dropdown-menu';
import { HlmMenubarImports } from '@spartan-ng/helm/menubar';

@Component({
  selector: 'app-menubar-page',
  imports: [HlmMenubarImports, HlmDropdownMenuImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Menubar</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm menubar samples.</p>
      </div>

      <hlm-menubar data-testid="app-menubar" class="w-fit">
        <button [hlmMenubarTrigger]="fileMenu">File</button>
        <button [hlmMenubarTrigger]="editMenu">Edit</button>
      </hlm-menubar>

      <ng-template #fileMenu>
        <hlm-dropdown-menu>
          <button hlmDropdownMenuItem (click)="lastAction.set('New Tab')">New Tab</button>
          <button hlmDropdownMenuItem (click)="lastAction.set('Print')">Print</button>
        </hlm-dropdown-menu>
      </ng-template>

      <ng-template #editMenu>
        <hlm-dropdown-menu>
          <button hlmDropdownMenuItem (click)="lastAction.set('Undo')">Undo</button>
          <button hlmDropdownMenuItem (click)="lastAction.set('Redo')">Redo</button>
        </hlm-dropdown-menu>
      </ng-template>

      @if (lastAction()) {
        <p id="menubar-action" class="text-sm text-muted-foreground">Action: {{ lastAction() }}</p>
      }
    </div>
  `,
})
export class MenubarPage {
  protected readonly lastAction = signal('');
}
