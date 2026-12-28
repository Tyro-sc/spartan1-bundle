import { Component, signal } from '@angular/core';
import { HlmButtonImports } from '@spartan-ng/helm/button';
import { HlmCollapsibleImports } from '@spartan-ng/helm/collapsible';

@Component({
  selector: 'app-collapsible-page',
  imports: [HlmCollapsibleImports, HlmButtonImports],
  template: `
    <div class="space-y-6 max-w-md">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Collapsible</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm collapsible samples.</p>
      </div>

      <hlm-collapsible id="details-collapsible" [(expanded)]="isOpen" class="space-y-2">
        <div class="flex items-center justify-between">
          <span class="text-sm font-semibold">Starred Repositories</span>
          <button hlmCollapsibleTrigger hlmBtn variant="outline" size="sm">Toggle</button>
        </div>
        <hlm-collapsible-content class="rounded-md border p-3 text-sm">
          @spartan-ng/brain and sc.tyro:spartan1-bundle
        </hlm-collapsible-content>
      </hlm-collapsible>

      <hlm-collapsible id="disabled-collapsible" [disabled]="true" class="space-y-2">
        <button hlmCollapsibleTrigger hlmBtn variant="outline" size="sm">Locked Section</button>
        <hlm-collapsible-content class="rounded-md border p-3 text-sm">
          Cannot open
        </hlm-collapsible-content>
      </hlm-collapsible>
    </div>
  `,
})
export class CollapsiblePage {
  protected readonly isOpen = signal(false);
}
