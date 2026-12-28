import { Component, signal } from '@angular/core';
import { HlmToggleImports } from '@spartan-ng/helm/toggle';
import { HlmToggleGroupImports } from '@spartan-ng/helm/toggle-group';

@Component({
  selector: 'app-toggle-page',
  imports: [HlmToggleImports, HlmToggleGroupImports],
  template: `
    <div class="space-y-8">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Toggle &amp; Toggle Group</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm toggle and toggle group samples.</p>
      </div>

      <section class="flex items-center gap-4">
        <button hlmToggle variant="outline" [(state)]="boldState">Bold</button>
        <button hlmToggle variant="outline" [disabled]="true">Disabled Toggle</button>
      </section>

      <section class="space-y-2">
        <h2 class="text-lg font-semibold">Single Toggle Group</h2>
        <hlm-toggle-group id="alignment-group" type="single" variant="outline" [(value)]="alignment">
          <button hlmToggleGroupItem value="left">Left</button>
          <button hlmToggleGroupItem value="center">Center</button>
          <button hlmToggleGroupItem value="right">Right</button>
        </hlm-toggle-group>
      </section>

      <section class="space-y-2">
        <h2 class="text-lg font-semibold">Multiple Toggle Group</h2>
        <hlm-toggle-group id="formatting-group" type="multiple" variant="outline" [(value)]="formatting">
          <button hlmToggleGroupItem value="bold">Bold</button>
          <button hlmToggleGroupItem value="italic">Italic</button>
          <button hlmToggleGroupItem value="underline">Underline</button>
        </hlm-toggle-group>
      </section>
    </div>
  `,
})
export class TogglePage {
  protected readonly boldState = signal<'on' | 'off'>('off');
  protected readonly alignment = signal<string | undefined>('left');
  protected readonly formatting = signal<string[]>(['bold']);
}
