import { Component, signal } from '@angular/core';
import { HlmAlertDialogImports } from '@spartan-ng/helm/alert-dialog';
import { HlmButtonImports } from '@spartan-ng/helm/button';

@Component({
  selector: 'app-alert-dialog-page',
  imports: [HlmAlertDialogImports, HlmButtonImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Alert Dialog</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm alert dialog samples.</p>
      </div>

      <hlm-alert-dialog>
        <button hlmAlertDialogTrigger hlmBtn variant="destructive">Delete Account</button>
        <hlm-alert-dialog-content *hlmAlertDialogPortal="let ctx">
          <hlm-alert-dialog-header>
            <h2 hlmAlertDialogTitle>Are you absolutely sure?</h2>
            <p hlmAlertDialogDescription>This action cannot be undone.</p>
          </hlm-alert-dialog-header>
          <hlm-alert-dialog-footer>
            <button hlmAlertDialogCancel (click)="status.set('cancelled'); ctx.close()">Cancel</button>
            <button hlmAlertDialogAction (click)="status.set('deleted'); ctx.close()">Continue</button>
          </hlm-alert-dialog-footer>
        </hlm-alert-dialog-content>
      </hlm-alert-dialog>

      @if (status()) {
        <p id="alert-status" class="text-sm text-muted-foreground">Status: {{ status() }}</p>
      }
    </div>
  `,
})
export class AlertDialogPage {
  protected readonly status = signal('');
}
