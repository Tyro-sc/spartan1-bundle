import { Component, computed, signal } from '@angular/core';
import { HlmAutocompleteImports } from '@spartan-ng/helm/autocomplete';

@Component({
  selector: 'app-autocomplete-page',
  imports: [HlmAutocompleteImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Autocomplete</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm autocomplete samples.</p>
      </div>

      <hlm-autocomplete
        id="framework-autocomplete"
        class="max-w-xs"
        [(search)]="search"
        [(value)]="selected"
      >
        <hlm-autocomplete-input placeholder="Search frameworks..." />
        <hlm-autocomplete-content *hlmAutocompletePortal>
          <hlm-autocomplete-empty>No frameworks found.</hlm-autocomplete-empty>
          <div hlmAutocompleteList>
            @for (item of filtered(); track item) {
              <hlm-autocomplete-item [value]="item">{{ item }}</hlm-autocomplete-item>
            }
          </div>
        </hlm-autocomplete-content>
      </hlm-autocomplete>

      @if (selected()) {
        <p id="autocomplete-value" class="text-sm text-muted-foreground">Selected: {{ selected() }}</p>
      }
    </div>
  `,
})
export class AutocompletePage {
  private readonly options = ['Angular', 'React', 'Svelte', 'Vue'];
  protected readonly search = signal('');
  protected readonly selected = signal<string | null>(null);
  protected readonly filtered = computed(() => {
    const q = this.search().toLowerCase().trim();
    return q ? this.options.filter((o) => o.toLowerCase().includes(q)) : this.options;
  });
}
