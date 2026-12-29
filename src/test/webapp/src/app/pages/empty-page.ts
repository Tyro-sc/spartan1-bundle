import { Component } from '@angular/core';
import { HlmEmptyImports } from '@spartan-ng/helm/empty';

@Component({
  selector: 'app-empty-page',
  imports: [HlmEmptyImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Empty</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm empty state samples.</p>
      </div>

      <div id="empty-projects" hlmEmpty class="max-w-md border">
        <div hlmEmptyHeader>
          <div hlmEmptyTitle>No projects yet</div>
          <div hlmEmptyDescription>Create your first project to get started.</div>
        </div>
      </div>
    </div>
  `,
})
export class EmptyPage {}
