import { Component, signal } from '@angular/core';
import { HlmContextMenuImports } from '@spartan-ng/helm/context-menu';
import { HlmDropdownMenuImports } from '@spartan-ng/helm/dropdown-menu';

@Component({
  selector: 'app-context-menu-page',
  imports: [HlmContextMenuImports, HlmDropdownMenuImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Context Menu</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm context menu samples.</p>
      </div>

      <div
        id="context-zone"
        [hlmContextMenuTrigger]="ctxMenu"
        class="flex h-36 w-72 items-center justify-center rounded-md border border-dashed text-sm"
      >
        Right click here
      </div>

      <ng-template #ctxMenu>
        <hlm-dropdown-menu>
          <hlm-dropdown-menu-group>
            <button hlmDropdownMenuItem (click)="lastAction.set('Copy')">Copy</button>
            <button hlmDropdownMenuItem (click)="lastAction.set('Paste')">Paste</button>
            <button hlmDropdownMenuItem disabled>Delete</button>
          </hlm-dropdown-menu-group>
        </hlm-dropdown-menu>
      </ng-template>

      @if (lastAction()) {
        <p id="context-action" class="text-sm text-muted-foreground">Action: {{ lastAction() }}</p>
      }
    </div>
  `,
})
export class ContextMenuPage {
  protected readonly lastAction = signal('');
}
