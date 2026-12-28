import { Component } from '@angular/core';
import { HlmButtonImports } from '@spartan-ng/helm/button';
import { HlmDrawerImports } from '@spartan-ng/helm/drawer';

@Component({
  selector: 'app-drawer-page',
  imports: [HlmDrawerImports, HlmButtonImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Drawer</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm drawer samples.</p>
      </div>

      <hlm-drawer>
        <button hlmDrawerTrigger hlmBtn variant="outline">Open Drawer</button>
        <hlm-drawer-content *hlmDrawerPortal="let ctx">
          <hlm-drawer-header>
            <h3 hlmDrawerTitle>Move Goal</h3>
            <p hlmDrawerDescription>Set your daily activity goal.</p>
          </hlm-drawer-header>
          <hlm-drawer-footer>
            <button hlmDrawerClose hlmBtn variant="outline">Close</button>
          </hlm-drawer-footer>
        </hlm-drawer-content>
      </hlm-drawer>
    </div>
  `,
})
export class DrawerPage {}
