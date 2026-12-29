import { Component, signal } from '@angular/core';
import { HlmSidebarImports } from '@spartan-ng/helm/sidebar';

@Component({
  selector: 'app-sidebar-page',
  imports: [HlmSidebarImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Sidebar</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm sidebar samples.</p>
      </div>

      <div id="demo-sidebar" hlmSidebarWrapper class="min-h-64 rounded-lg border">
        <hlm-sidebar collapsible="icon">
          <div hlmSidebarContent>
            <div hlmSidebarGroup>
              <div hlmSidebarGroupLabel>Application</div>
              <div hlmSidebarGroupContent>
                <ul hlmSidebarMenu>
                  <li hlmSidebarMenuItem>
                    <button hlmSidebarMenuButton (click)="activeItem.set('Dashboard')">Dashboard</button>
                  </li>
                  <li hlmSidebarMenuItem>
                    <button hlmSidebarMenuButton (click)="activeItem.set('Projects')">Projects</button>
                  </li>
                </ul>
              </div>
            </div>
          </div>
        </hlm-sidebar>
        <main hlmSidebarInset class="p-4">
          <button hlmSidebarTrigger></button>
          <p id="sidebar-active" class="mt-2 text-sm text-muted-foreground">Active: {{ activeItem() }}</p>
        </main>
      </div>
    </div>
  `,
})
export class SidebarPage {
  protected readonly activeItem = signal('Dashboard');
}
