import { Component } from '@angular/core';
import { HlmCardImports } from '@spartan-ng/helm/card';

@Component({
  selector: 'app-card-page',
  imports: [HlmCardImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Card</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm card samples.</p>
      </div>

      <section id="project-card" hlmCard class="max-w-md">
        <div hlmCardHeader>
          <h3 hlmCardTitle>Create project</h3>
          <p hlmCardDescription>Deploy your new project in one-click.</p>
        </div>
        <div hlmCardContent>
          <p>Card body content.</p>
        </div>
      </section>
    </div>
  `,
})
export class CardPage {}
