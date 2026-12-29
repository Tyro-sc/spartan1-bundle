import { Component, signal } from '@angular/core';
import { HlmComboboxImports } from '@spartan-ng/helm/combobox';

@Component({
  selector: 'app-combobox-page',
  imports: [HlmComboboxImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Combobox</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm combobox samples.</p>
      </div>

      <hlm-combobox id="fruit-combobox" class="max-w-xs" [(value)]="selected">
        <hlm-combobox-input placeholder="Select a fruit..." />
        <hlm-combobox-content *hlmComboboxPortal>
          <hlm-combobox-empty>No fruit found.</hlm-combobox-empty>
          <div hlmComboboxList>
            @for (fruit of fruits; track fruit) {
              <hlm-combobox-item [value]="fruit">{{ fruit }}</hlm-combobox-item>
            }
          </div>
        </hlm-combobox-content>
      </hlm-combobox>

      @if (selected()) {
        <p id="combobox-value" class="text-sm text-muted-foreground">Selected: {{ selected() }}</p>
      }
    </div>
  `,
})
export class ComboboxPage {
  protected readonly fruits = ['Apple', 'Banana', 'Blueberry', 'Cherry'];
  protected readonly selected = signal<string | null>(null);
}
