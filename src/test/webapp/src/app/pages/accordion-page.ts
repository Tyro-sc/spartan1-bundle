import { Component } from '@angular/core';
import { HlmAccordionImports } from '@spartan-ng/helm/accordion';

@Component({
  selector: 'app-accordion-page',
  imports: [HlmAccordionImports],
  template: `
    <div class="space-y-6 max-w-lg">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Accordion</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm accordion samples.</p>
      </div>

      <div hlmAccordion id="faq-accordion">
        <div hlmAccordionItem>
          <hlm-accordion-trigger>Is it accessible?</hlm-accordion-trigger>
          <hlm-accordion-content>Yes. It adheres to the WAI-ARIA design pattern.</hlm-accordion-content>
        </div>

        <div hlmAccordionItem [isOpened]="true">
          <hlm-accordion-trigger>Is it styled?</hlm-accordion-trigger>
          <hlm-accordion-content>Yes. It comes with default Tailwind styles.</hlm-accordion-content>
        </div>

        <div hlmAccordionItem [disabled]="true">
          <hlm-accordion-trigger>Disabled item</hlm-accordion-trigger>
          <hlm-accordion-content>Hidden content.</hlm-accordion-content>
        </div>
      </div>
    </div>
  `,
})
export class AccordionPage {}
