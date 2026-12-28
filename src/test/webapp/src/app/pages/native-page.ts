import { Component, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { HlmButtonImports } from '@spartan-ng/helm/button';
import { HlmInputImports } from '@spartan-ng/helm/input';
import { HlmLabelImports } from '@spartan-ng/helm/label';
import { HlmTableImports } from '@spartan-ng/helm/table';

@Component({
  selector: 'app-native-page',
  imports: [FormsModule, HlmButtonImports, HlmInputImports, HlmLabelImports, HlmTableImports],
  template: `
    <div class="space-y-8">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Native HTML5 Wrappers</h1>
        <p class="text-sm text-muted-foreground">
          Spartan directives applied to native HTML5 elements handled directly by tyro-web.
        </p>
      </div>

      <section class="space-y-4 max-w-md">
        <div class="space-y-2">
          <label hlmLabel for="full-name">Full Name</label>
          <input hlmInput id="full-name" type="text" [(ngModel)]="fullName" placeholder="Enter your name" />
        </div>

        <div class="flex items-center gap-3">
          <button hlmBtn type="button" (click)="saved.set(fullName())">Save</button>
          <button hlmBtn variant="secondary" type="button" disabled>Disabled</button>
        </div>

        @if (saved()) {
          <p id="saved-status" class="text-sm text-muted-foreground">Saved: {{ saved() }}</p>
        }
      </section>

      <section class="space-y-2">
        <h2 class="text-lg font-semibold">Native Table</h2>
        <div hlmTableContainer>
          <table hlmTable id="native-table">
            <thead hlmTHead>
              <tr hlmTr>
                <th hlmTh>Name</th>
                <th hlmTh>Role</th>
              </tr>
            </thead>
            <tbody hlmTBody>
              <tr hlmTr>
                <td hlmTd>Ada Lovelace</td>
                <td hlmTd>Mathematician</td>
              </tr>
              <tr hlmTr>
                <td hlmTd>Grace Hopper</td>
                <td hlmTd>Computer Scientist</td>
              </tr>
            </tbody>
          </table>
        </div>
      </section>
    </div>
  `,
})
export class NativePage {
  protected readonly fullName = signal('');
  protected readonly saved = signal('');
}
