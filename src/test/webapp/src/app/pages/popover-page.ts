import { Component } from '@angular/core';
import { HlmButtonImports } from '@spartan-ng/helm/button';
import { HlmPopoverImports } from '@spartan-ng/helm/popover';

@Component({
  selector: 'app-popover-page',
  imports: [HlmPopoverImports, HlmButtonImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Popover</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm popover samples.</p>
      </div>

      <hlm-popover>
        <button hlmPopoverTrigger hlmBtn variant="outline">Open Popover</button>
        <hlm-popover-content *hlmPopoverPortal="let ctx">
          <p>Popover dimensions and quick settings.</p>
        </hlm-popover-content>
      </hlm-popover>
    </div>
  `,
})
export class PopoverPage {}
