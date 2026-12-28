import { Component, signal } from '@angular/core';
import { HlmLabelImports } from '@spartan-ng/helm/label';
import { HlmSliderImports } from '@spartan-ng/helm/slider';

@Component({
  selector: 'app-slider-page',
  imports: [HlmSliderImports, HlmLabelImports],
  template: `
    <div class="space-y-8 max-w-md">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Slider</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm slider samples.</p>
      </div>

      <div class="space-y-3">
        <label hlmLabel for="volume-slider">Volume</label>
        <hlm-slider
          id="volume-slider"
          aria-label="Volume"
          [min]="0"
          [max]="100"
          [step]="5"
          [(value)]="volume"
        />
        <p id="volume-value" class="text-sm text-muted-foreground">Value: {{ volume()[0] }}</p>
      </div>

      <div class="space-y-3">
        <label hlmLabel for="locked-slider">Locked Level</label>
        <hlm-slider
          id="locked-slider"
          aria-label="Locked Level"
          [min]="0"
          [max]="100"
          [value]="[30]"
          [disabled]="true"
        />
      </div>

      <div class="space-y-3">
        <label hlmLabel for="large-slider">Large Range</label>
        <hlm-slider
          id="large-slider"
          aria-label="Large Range"
          [min]="0"
          [max]="1000"
          [step]="1"
          [(value)]="largeRange"
        />
      </div>
    </div>
  `,
})
export class SliderPage {
  protected readonly volume = signal<number[]>([50]);
  protected readonly largeRange = signal<number[]>([0]);
}
