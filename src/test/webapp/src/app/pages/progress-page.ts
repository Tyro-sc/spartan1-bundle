import { Component, signal } from '@angular/core';
import { HlmButtonImports } from '@spartan-ng/helm/button';
import { HlmProgressImports } from '@spartan-ng/helm/progress';

@Component({
  selector: 'app-progress-page',
  imports: [HlmProgressImports, HlmButtonImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Progress</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm progress bar samples.</p>
      </div>

      <div class="max-w-md space-y-4">
        <hlm-progress aria-label="Upload progress" [value]="value()" [max]="100">
          <hlm-progress-indicator />
        </hlm-progress>

        <button hlmBtn variant="outline" (click)="value.set(85)">Advance</button>
      </div>
    </div>
  `,
})
export class ProgressPage {
  protected readonly value = signal(40);
}
