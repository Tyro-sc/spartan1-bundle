import { Component } from '@angular/core';
import { HlmAvatarImports } from '@spartan-ng/helm/avatar';

@Component({
  selector: 'app-avatar-page',
  imports: [HlmAvatarImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Avatar</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm avatar samples.</p>
      </div>

      <div class="flex items-center gap-4">
        <hlm-avatar id="user-avatar">
          <span hlmAvatarFallback>DA</span>
        </hlm-avatar>
      </div>
    </div>
  `,
})
export class AvatarPage {}
