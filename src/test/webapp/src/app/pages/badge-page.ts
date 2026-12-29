import { Component } from '@angular/core';
import { HlmBadgeImports } from '@spartan-ng/helm/badge';

@Component({
  selector: 'app-badge-page',
  imports: [HlmBadgeImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Badge</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm badge samples.</p>
      </div>

      <div class="flex gap-2">
        <span id="status-badge" hlmBadge>Active</span>
        <span id="beta-badge" hlmBadge variant="secondary">Beta</span>
      </div>
    </div>
  `,
})
export class BadgePage {}
