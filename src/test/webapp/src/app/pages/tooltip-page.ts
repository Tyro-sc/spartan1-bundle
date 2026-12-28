import { Component } from '@angular/core';
import { HlmButtonImports } from '@spartan-ng/helm/button';
import { HlmTooltipImports } from '@spartan-ng/helm/tooltip';

@Component({
  selector: 'app-tooltip-page',
  imports: [HlmTooltipImports, HlmButtonImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Tooltip</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm tooltip samples.</p>
      </div>

      <button hlmBtn variant="outline" [hlmTooltip]="'Add to library'" [showDelay]="50" [hideDelay]="50">
        Hover Me
      </button>
    </div>
  `,
})
export class TooltipPage {}
