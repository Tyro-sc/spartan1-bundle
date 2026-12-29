import { Component } from '@angular/core';
import { HlmTabsImports } from '@spartan-ng/helm/tabs';

@Component({
  selector: 'app-tabs-page',
  imports: [HlmTabsImports],
  template: `
    <div class="space-y-6 max-w-lg">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Tabs</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm tabs samples.</p>
      </div>

      <hlm-tabs id="settings-tabs" tab="account">
        <hlm-tabs-list aria-label="Settings">
          <button hlmTabsTrigger="account">Account</button>
          <button hlmTabsTrigger="password">Password</button>
          <button hlmTabsTrigger="billing" [disabled]="true">Billing</button>
        </hlm-tabs-list>
        <div hlmTabsContent="account" class="rounded-md border p-4 text-sm">
          Manage your account profile settings.
        </div>
        <div hlmTabsContent="password" class="rounded-md border p-4 text-sm">
          Change your password and security options.
        </div>
        <div hlmTabsContent="billing" class="rounded-md border p-4 text-sm">
          Billing details.
        </div>
      </hlm-tabs>
    </div>
  `,
})
export class TabsPage {}
