import { Component, signal } from '@angular/core';
import { HlmPaginationImports } from '@spartan-ng/helm/pagination';

@Component({
  selector: 'app-pagination-page',
  imports: [HlmPaginationImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Pagination</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm pagination samples.</p>
      </div>

      <nav id="items-pagination" hlmPagination>
        <ul hlmPaginationContent>
          <li hlmPaginationItem>
            <hlm-pagination-previous (click)="prev()" />
          </li>
          @for (p of pages; track p) {
            <li hlmPaginationItem>
              <button type="button" hlmPaginationLink [isActive]="currentPage() === p" (click)="currentPage.set(p)">{{ p }}</button>
            </li>
          }
          <li hlmPaginationItem>
            <hlm-pagination-next (click)="next()" />
          </li>
        </ul>
      </nav>

      <p id="pagination-status" class="text-sm text-muted-foreground">Page: {{ currentPage() }}</p>
    </div>
  `,
})
export class PaginationPage {
  protected readonly pages = [1, 2, 3];
  protected readonly currentPage = signal(1);

  protected prev(): void {
    this.currentPage.update((p) => Math.max(1, p - 1));
  }

  protected next(): void {
    this.currentPage.update((p) => Math.min(3, p + 1));
  }
}
