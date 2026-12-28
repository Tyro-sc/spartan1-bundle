import { Component, signal } from '@angular/core';
import { HlmInputOtpImports } from '@spartan-ng/helm/input-otp';
import { HlmLabelImports } from '@spartan-ng/helm/label';

@Component({
  selector: 'app-input-otp-page',
  imports: [HlmInputOtpImports, HlmLabelImports],
  template: `
    <div class="space-y-8 max-w-md">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Input OTP</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm one-time password input samples.</p>
      </div>

      <div class="space-y-2">
        <label hlmLabel for="otp-code-input">Verification Code</label>
        <hlm-input-otp id="otp-code" inputId="otp-code-input" [length]="6" [(value)]="code">
          <div hlmInputOtpGroup>
            <hlm-input-otp-slot [index]="0" />
            <hlm-input-otp-slot [index]="1" />
            <hlm-input-otp-slot [index]="2" />
          </div>
          <hlm-input-otp-separator />
          <div hlmInputOtpGroup>
            <hlm-input-otp-slot [index]="3" />
            <hlm-input-otp-slot [index]="4" />
            <hlm-input-otp-slot [index]="5" />
          </div>
        </hlm-input-otp>
        <p id="otp-value" class="text-sm text-muted-foreground">Code: {{ code() }}</p>
      </div>

      <div class="space-y-2">
        <label hlmLabel for="otp-disabled-input">Locked OTP</label>
        <hlm-input-otp id="otp-disabled" inputId="otp-disabled-input" [length]="4" value="1234" [disabled]="true">
          <div hlmInputOtpGroup>
            <hlm-input-otp-slot [index]="0" />
            <hlm-input-otp-slot [index]="1" />
            <hlm-input-otp-slot [index]="2" />
            <hlm-input-otp-slot [index]="3" />
          </div>
        </hlm-input-otp>
      </div>
    </div>
  `,
})
export class InputOtpPage {
  protected readonly code = signal('');
}
