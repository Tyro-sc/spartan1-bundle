import { Component } from '@angular/core';
import { HlmButtonImports } from '@spartan-ng/helm/button';
import { HlmSheetImports } from '@spartan-ng/helm/sheet';

@Component({
  selector: 'app-sheet-page',
  imports: [HlmSheetImports, HlmButtonImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Sheet</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm sheet samples.</p>
      </div>

      <hlm-sheet side="right">
        <button hlmSheetTrigger hlmBtn variant="outline">Open Sheet</button>
        <hlm-sheet-content *hlmSheetPortal="let ctx">
          <hlm-sheet-header>
            <h3 hlmSheetTitle>Edit Settings</h3>
            <p hlmSheetDescription>Adjust your workspace preferences here.</p>
          </hlm-sheet-header>
          <hlm-sheet-footer>
            <button hlmBtn variant="outline" (click)="ctx.close()">Save Changes</button>
          </hlm-sheet-footer>
        </hlm-sheet-content>
      </hlm-sheet>
    </div>
  `,
})
export class SheetPage {}
