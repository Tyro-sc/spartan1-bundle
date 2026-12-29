import { Component, signal } from '@angular/core';
import { HlmCommandImports } from '@spartan-ng/helm/command';

@Component({
  selector: 'app-command-page',
  imports: [HlmCommandImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Command</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm command palette samples.</p>
      </div>

      <hlm-command id="app-command" class="max-w-md rounded-lg border shadow-md">
        <hlm-command-input placeholder="Type a command or search..." />
        <hlm-command-list>
          <hlm-command-group>
            <hlm-command-group-label>Suggestions</hlm-command-group-label>
            <button hlmCommandItem value="Calendar" (selected)="lastCommand.set('Calendar')">
              Calendar
              <span hlmCommandShortcut>⌘P</span>
            </button>
            <button hlmCommandItem value="Search Emoji" (selected)="lastCommand.set('Search Emoji')">Search Emoji</button>
            <button hlmCommandItem value="Calculator" (selected)="lastCommand.set('Calculator')">Calculator</button>
          </hlm-command-group>
          <hlm-command-separator />
          <hlm-command-group>
            <hlm-command-group-label>Settings</hlm-command-group-label>
            <button hlmCommandItem value="Profile" (selected)="lastCommand.set('Profile')">Profile</button>
            <button hlmCommandItem value="Billing" (selected)="lastCommand.set('Billing')">Billing</button>
          </hlm-command-group>
        </hlm-command-list>
        <div *hlmCommandEmptyState hlmCommandEmpty>No results found.</div>
      </hlm-command>

      @if (lastCommand()) {
        <p id="command-selected" class="text-sm text-muted-foreground">Executed: {{ lastCommand() }}</p>
      }
    </div>
  `,
})
export class CommandPage {
  protected readonly lastCommand = signal('');
}
