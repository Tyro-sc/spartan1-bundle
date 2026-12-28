import { Component, signal } from '@angular/core';
import { HlmLabelImports } from '@spartan-ng/helm/label';
import { HlmSelectImports } from '@spartan-ng/helm/select';

@Component({
  selector: 'app-select-page',
  imports: [HlmSelectImports, HlmLabelImports],
  template: `
    <div class="space-y-8 max-w-md">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Select</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm select samples.</p>
      </div>

      <div class="space-y-2">
        <label hlmLabel for="fruit-select">Fruit</label>
        <hlm-select [(value)]="fruit">
          <hlm-select-trigger buttonId="fruit-select" class="w-56">
            <hlm-select-value placeholder="Select a fruit" />
          </hlm-select-trigger>
          <hlm-select-content *hlmSelectPortal>
            <hlm-select-item value="Apple">Apple</hlm-select-item>
            <hlm-select-item value="Banana">Banana</hlm-select-item>
            <hlm-select-item value="Chef's Special">Chef's Special</hlm-select-item>
            <hlm-select-item value="Durian" [disabled]="true">Durian</hlm-select-item>
          </hlm-select-content>
        </hlm-select>
      </div>

      <div class="space-y-2">
        <label hlmLabel for="tz-select">Timezone</label>
        <hlm-select [(value)]="timezone">
          <hlm-select-trigger buttonId="tz-select" class="w-56">
            <hlm-select-value placeholder="Select timezone" />
          </hlm-select-trigger>
          <hlm-select-content *hlmSelectPortal>
            <hlm-select-group>
              <hlm-select-label>North America</hlm-select-label>
              <hlm-select-item value="EST">Eastern (EST)</hlm-select-item>
              <hlm-select-item value="PST">Pacific (PST)</hlm-select-item>
            </hlm-select-group>
            <hlm-select-group>
              <hlm-select-label>Europe</hlm-select-label>
              <hlm-select-item value="CET">Central European (CET)</hlm-select-item>
            </hlm-select-group>
          </hlm-select-content>
        </hlm-select>
      </div>

      <div class="space-y-2">
        <label hlmLabel for="locked-select">Locked Select</label>
        <hlm-select [disabled]="true">
          <hlm-select-trigger buttonId="locked-select" class="w-56">
            <hlm-select-value placeholder="Disabled" />
          </hlm-select-trigger>
          <hlm-select-content *hlmSelectPortal>
            <hlm-select-item value="One">One</hlm-select-item>
          </hlm-select-content>
        </hlm-select>
      </div>

      <div class="space-y-2">
        <label hlmLabel for="tags-select">Tags</label>
        <hlm-select-multiple [(value)]="tags">
          <hlm-select-trigger buttonId="tags-select" class="w-56">
            <hlm-select-value placeholder="Select tags" />
          </hlm-select-trigger>
          <hlm-select-content *hlmSelectPortal>
            <hlm-select-item value="Groovy">Groovy</hlm-select-item>
            <hlm-select-item value="Angular">Angular</hlm-select-item>
            <hlm-select-item value="Spartan">Spartan</hlm-select-item>
          </hlm-select-content>
        </hlm-select-multiple>
      </div>
    </div>
  `,
})
export class SelectPage {
  protected readonly fruit = signal<string | undefined>(undefined);
  protected readonly timezone = signal<string | undefined>(undefined);
  protected readonly tags = signal<string[]>([]);
}
