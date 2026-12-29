import { Component } from '@angular/core';
import { HlmButtonImports } from '@spartan-ng/helm/button';
import { HlmHoverCardImports } from '@spartan-ng/helm/hover-card';

@Component({
  selector: 'app-hover-card-page',
  imports: [HlmHoverCardImports, HlmButtonImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Hover Card</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm hover card samples.</p>
      </div>

      <hlm-hover-card>
        <button hlmHoverCardTrigger hlmBtn variant="link">@spartan-ng</button>
        <hlm-hover-card-content *hlmHoverCardPortal>
          <p>Accessible Angular UI primitives styled with Tailwind CSS.</p>
        </hlm-hover-card-content>
      </hlm-hover-card>
    </div>
  `,
})
export class HoverCardPage {}
