import { Component, signal } from '@angular/core';
import { HlmDatePickerImports } from '@spartan-ng/helm/date-picker';

@Component({
  selector: 'app-date-picker-page',
  imports: [HlmDatePickerImports],
  template: `
    <div class="space-y-6">
      <div>
        <h1 class="text-2xl font-bold tracking-tight">Date Picker</h1>
        <p class="text-sm text-muted-foreground">Spartan Helm date picker samples.</p>
      </div>

      <hlm-date-picker
        id="demo-date-picker"
        [autoCloseOnSelect]="true"
        [defaultFocusedDate]="initialDate"
        [(date)]="selectedDate"
      >
        <hlm-date-picker-trigger>
          <span>Pick a date</span>
        </hlm-date-picker-trigger>
      </hlm-date-picker>

      @if (selectedDate(); as d) {
        <p id="date-picker-selected" class="text-sm text-muted-foreground">Selected: {{ d.getFullYear() }}-{{ d.getMonth() + 1 }}-{{ d.getDate() }}</p>
      }
    </div>
  `,
})
export class DatePickerPage {
  protected readonly initialDate = new Date(2026, 5, 1);
  protected readonly selectedDate = signal<Date | undefined>(undefined);
}
