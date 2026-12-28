import { Component, signal } from '@angular/core';
import { HlmLabelImports } from '@spartan-ng/helm/label';
import { HlmRadioGroupImports } from '@spartan-ng/helm/radio-group';

@Component({
  selector: 'app-radio-group-page',
  imports: [HlmRadioGroupImports, HlmLabelImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Radio Group</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm radio group samples.</p>
      </div>

      <hlm-radio-group id="plan-group" [value]="plan()" (valueChange)="plan.set($event)">
        <label class="flex items-center gap-3" hlmLabel>
          <hlm-radio value="free">
            <hlm-radio-indicator indicator />
          </hlm-radio>
          Free
        </label>
        <label class="flex items-center gap-3" hlmLabel>
          <hlm-radio value="pro">
            <hlm-radio-indicator indicator />
          </hlm-radio>
          Pro
        </label>
        <div class="flex items-center gap-3">
          <hlm-radio inputId="enterprise-radio" value="enterprise" [disabled]="true" aria-describedby="enterprise-hint">
            <hlm-radio-indicator indicator />
          </hlm-radio>
          <label hlmLabel for="enterprise-radio">Enterprise</label>
          <span id="enterprise-hint" class="text-xs text-muted-foreground">Contact sales</span>
        </div>
      </hlm-radio-group>

      <p id="selected-plan" class="text-sm text-muted-foreground">Selected: {{ plan() }}</p>

      <hlm-radio-group id="disabled-group" [disabled]="true" value="locked">
        <label class="flex items-center gap-3" hlmLabel>
          <hlm-radio value="locked">
            <hlm-radio-indicator indicator />
          </hlm-radio>
          Group Disabled
        </label>
      </hlm-radio-group>
    </div>
  `,
})
export class RadioGroupPage {
  protected readonly plan = signal<string>('pro');
}
