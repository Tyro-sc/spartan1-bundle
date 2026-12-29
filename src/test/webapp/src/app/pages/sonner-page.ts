import { Component } from '@angular/core';
import { toast } from '@spartan-ng/brain/sonner';
import { HlmButtonImports } from '@spartan-ng/helm/button';
import { HlmToasterImports } from '@spartan-ng/helm/sonner';

@Component({
  selector: 'app-sonner-page',
  imports: [HlmToasterImports, HlmButtonImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Sonner</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm toast notification samples.</p>
      </div>

      <hlm-toaster [closeButton]="true" />

      <button hlmBtn variant="outline" (click)="showToast()">Show Toast</button>
    </div>
  `,
})
export class SonnerPage {
  protected showToast(): void {
    toast('Event has been created', {
      description: 'Sunday, December 03, 2023 at 9:00 AM',
      duration: 60000,
    });
  }
}
