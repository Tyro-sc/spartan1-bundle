import { Component, signal } from '@angular/core';
import { HlmCheckboxImports } from '@spartan-ng/helm/checkbox';
import { HlmLabelImports } from '@spartan-ng/helm/label';

@Component({
  selector: 'app-checkbox-page',
  imports: [HlmCheckboxImports, HlmLabelImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Checkbox</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm checkbox samples.</p>
      </div>

      <div class="space-y-4">
        <div class="flex items-center gap-3">
          <hlm-checkbox inputId="newsletter-cb" [(checked)]="newsletter" />
          <label hlmLabel for="newsletter-cb">Subscribe to newsletter</label>
        </div>

        <div class="flex items-center gap-3">
          <hlm-checkbox inputId="remember-cb" [checked]="true" />
          <label hlmLabel for="remember-cb">Remember me</label>
        </div>

        <div class="flex items-center gap-3">
          <hlm-checkbox inputId="disabled-cb" [disabled]="true" />
          <label hlmLabel for="disabled-cb">Disabled option</label>
        </div>

        <div class="flex items-center gap-3">
          <hlm-checkbox inputId="invalid-cb" [forceInvalid]="true" aria-describedby="invalid-cb-error" />
          <label hlmLabel for="invalid-cb">Required consent</label>
          <span id="invalid-cb-error" class="text-xs text-destructive">You must accept</span>
        </div>

        <div class="flex items-center gap-3">
          <hlm-checkbox inputId="special-cb" />
          <label hlmLabel for="special-cb">Accept 'Terms' &amp; "Privacy"</label>
        </div>

        <div class="flex items-center gap-3">
          <input id="native-cb" type="checkbox" />
          <label hlmLabel for="native-cb">Native checkbox</label>
        </div>
      </div>
    </div>
  `,
})
export class CheckboxPage {
  protected readonly newsletter = signal(false);
}
