import { Component, signal } from '@angular/core';
import { HlmLabelImports } from '@spartan-ng/helm/label';
import { HlmSwitchImports } from '@spartan-ng/helm/switch';

@Component({
  selector: 'app-switch-page',
  imports: [HlmSwitchImports, HlmLabelImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Switch</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm switch samples.</p>
      </div>

      <div class="space-y-4">
        <div class="flex items-center gap-3">
          <hlm-switch id="airplane-mode" [(checked)]="airplaneMode" />
          <label hlmLabel for="airplane-mode">Airplane Mode</label>
        </div>

        <div class="flex items-center gap-3">
          <hlm-switch id="notifications-switch" [checked]="true" />
          <label hlmLabel for="notifications-switch">Notifications</label>
        </div>

        <div class="flex items-center gap-3">
          <hlm-switch id="locked-switch" [disabled]="true" />
          <label hlmLabel for="locked-switch">Locked Setting</label>
        </div>
      </div>
    </div>
  `,
})
export class SwitchPage {
  protected readonly airplaneMode = signal(false);
}
