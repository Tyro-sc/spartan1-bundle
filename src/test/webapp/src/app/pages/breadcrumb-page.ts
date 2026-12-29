import { Component } from '@angular/core';
import { HlmBreadcrumbImports } from '@spartan-ng/helm/breadcrumb';

@Component({
  selector: 'app-breadcrumb-page',
  imports: [HlmBreadcrumbImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Breadcrumb</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm breadcrumb samples.</p>
      </div>

      <nav id="page-breadcrumb" hlmBreadcrumb>
        <ol hlmBreadcrumbList>
          <li hlmBreadcrumbItem>
            <a hlmBreadcrumbLink link="/native">Home</a>
          </li>
          <li hlmBreadcrumbSeparator></li>
          <li hlmBreadcrumbItem>
            <a hlmBreadcrumbLink link="/tabs">Components</a>
          </li>
          <li hlmBreadcrumbSeparator></li>
          <li hlmBreadcrumbItem>
            <span hlmBreadcrumbPage>Breadcrumb</span>
          </li>
        </ol>
      </nav>
    </div>
  `,
})
export class BreadcrumbPage {}
