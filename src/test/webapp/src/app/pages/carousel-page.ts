import { Component } from '@angular/core';
import { HlmCarouselImports } from '@spartan-ng/helm/carousel';

@Component({
  selector: 'app-carousel-page',
  imports: [HlmCarouselImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Carousel</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm carousel samples.</p>
      </div>

      <div class="mx-auto w-full max-w-xs px-12">
        <hlm-carousel id="demo-carousel">
          <hlm-carousel-content>
            @for (slide of slides; track slide) {
              <hlm-carousel-item>
                <div class="flex aspect-square items-center justify-center rounded-lg border p-6 text-2xl font-semibold">
                  {{ slide }}
                </div>
              </hlm-carousel-item>
            }
          </hlm-carousel-content>
          <button hlmCarouselPrevious></button>
          <button hlmCarouselNext></button>
        </hlm-carousel>
      </div>
    </div>
  `,
})
export class CarouselPage {
  protected readonly slides = ['Slide 1', 'Slide 2', 'Slide 3'];
}
