import { Component, signal } from '@angular/core';
import { HlmButtonImports } from '@spartan-ng/helm/button';
import { HlmFieldImports } from '@spartan-ng/helm/field';
import { HlmInputImports } from '@spartan-ng/helm/input';

@Component({
  selector: 'app-field-page',
  imports: [HlmFieldImports, HlmInputImports, HlmButtonImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Field</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm field samples.</p>
      </div>

      <div class="max-w-md space-y-4">
        <div id="email-field" hlmField [attr.data-invalid]="invalid() ? 'true' : null">
          <label hlmFieldLabel for="email-input">Email</label>
          <input id="email-input" hlmInput type="email" [attr.aria-invalid]="invalid() ? 'true' : null" />
          <p hlmFieldDescription>We will never share your email.</p>
          @if (invalid()) {
            <hlm-field-error forceShow>Please enter a valid email address.</hlm-field-error>
          }
        </div>

        <button hlmBtn variant="outline" (click)="invalid.set(!invalid())">Toggle Invalid</button>
      </div>
    </div>
  `,
})
export class FieldPage {
  protected readonly invalid = signal(true);
}
