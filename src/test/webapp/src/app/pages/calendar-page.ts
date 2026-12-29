import { Component, signal } from '@angular/core';
import { HlmCalendarImports } from '@spartan-ng/helm/calendar';

@Component({
  selector: 'app-calendar-page',
  imports: [HlmCalendarImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Calendar</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm calendar samples.</p>
      </div>

      <hlm-calendar
        id="demo-calendar"
        [defaultFocusedDate]="initialDate"
        [(date)]="selectedDate"
      />

      @if (selectedDate(); as d) {
        <p id="calendar-selected" class="text-sm text-muted-foreground">Selected: {{ d.getFullYear() }}-{{ d.getMonth() + 1 }}-{{ d.getDate() }}</p>
      }
    </div>
  `,
})
export class CalendarPage {
  protected readonly initialDate = new Date(2026, 5, 1);
  protected readonly selectedDate = signal<Date | undefined>(undefined);
}
