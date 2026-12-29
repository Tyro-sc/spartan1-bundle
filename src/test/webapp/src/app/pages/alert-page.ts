import { Component } from '@angular/core';
import { HlmAlertImports } from '@spartan-ng/helm/alert';

@Component({
  selector: 'app-alert-page',
  imports: [HlmAlertImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Alert</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm alert samples.</p>
      </div>

      <div class="max-w-lg space-y-4">
        <div id="info-alert" hlmAlert>
          <h4 hlmAlertTitle>Heads up!</h4>
          <p hlmAlertDescription>You can add components to your app using the CLI.</p>
        </div>

        <div id="error-alert" hlmAlert variant="destructive">
          <h4 hlmAlertTitle>Error</h4>
          <p hlmAlertDescription>Your session has expired. Please log in again.</p>
        </div>
      </div>
    </div>
  `,
})
export class AlertPage {}
