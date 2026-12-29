import { Component, signal } from '@angular/core';
import { HlmButtonImports } from '@spartan-ng/helm/button';
import { HlmSpinnerImports } from '@spartan-ng/helm/spinner';

@Component({
  selector: 'app-spinner-page',
  imports: [HlmSpinnerImports, HlmButtonImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Spinner</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm spinner samples.</p>
      </div>

      <div class="flex items-center gap-4">
        @if (loading()) {
          <hlm-spinner id="loading-spinner" />
        }
        <button hlmBtn variant="outline" (click)="loading.set(!loading())">Toggle Loading</button>
      </div>
    </div>
  `,
})
export class SpinnerPage {
  protected readonly loading = signal(true);
}
