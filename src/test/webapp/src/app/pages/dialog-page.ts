import { Component } from '@angular/core';
import { HlmButtonImports } from '@spartan-ng/helm/button';
import { HlmDialogImports } from '@spartan-ng/helm/dialog';

@Component({
  selector: 'app-dialog-page',
  imports: [HlmDialogImports, HlmButtonImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Dialog</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm dialog samples.</p>
      </div>

      <hlm-dialog>
        <button hlmDialogTrigger hlmBtn>Edit Profile</button>
        <hlm-dialog-content *hlmDialogPortal="let ctx">
          <hlm-dialog-header>
            <h3 hlmDialogTitle>Edit Profile</h3>
            <p hlmDialogDescription>Make changes to your profile here.</p>
          </hlm-dialog-header>
          <hlm-dialog-footer>
            <button hlmBtn variant="outline" (click)="ctx.close()">Done</button>
          </hlm-dialog-footer>
        </hlm-dialog-content>
      </hlm-dialog>

      <hlm-dialog>
        <button hlmDialogTrigger hlmBtn variant="outline">Open Frameless Dialog</button>
        <hlm-dialog-content *hlmDialogPortal="let ctx" [showCloseButton]="false">
          <hlm-dialog-header>
            <h3 hlmDialogTitle>Keyboard Dismiss</h3>
            <p hlmDialogDescription>Press Escape to close this dialog.</p>
          </hlm-dialog-header>
        </hlm-dialog-content>
      </hlm-dialog>
    </div>
  `,
})
export class DialogPage {}
