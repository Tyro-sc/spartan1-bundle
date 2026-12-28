import { Routes } from '@angular/router';
import { AccordionPage } from './pages/accordion-page';
import { AlertDialogPage } from './pages/alert-dialog-page';
import { CheckboxPage } from './pages/checkbox-page';
import { CollapsiblePage } from './pages/collapsible-page';
import { DialogPage } from './pages/dialog-page';
import { DrawerPage } from './pages/drawer-page';
import { InputOtpPage } from './pages/input-otp-page';
import { NativePage } from './pages/native-page';
import { RadioGroupPage } from './pages/radio-group-page';
import { SelectPage } from './pages/select-page';
import { SheetPage } from './pages/sheet-page';
import { SliderPage } from './pages/slider-page';
import { SwitchPage } from './pages/switch-page';
import { TabsPage } from './pages/tabs-page';
import { TogglePage } from './pages/toggle-page';

export const routes: Routes = [
  { path: '', redirectTo: 'native', pathMatch: 'full' },
  { path: 'native', component: NativePage },
  { path: 'checkbox', component: CheckboxPage },
  { path: 'switch', component: SwitchPage },
  { path: 'radio-group', component: RadioGroupPage },
  { path: 'select', component: SelectPage },
  { path: 'slider', component: SliderPage },
  { path: 'toggle', component: TogglePage },
  { path: 'input-otp', component: InputOtpPage },
  { path: 'accordion', component: AccordionPage },
  { path: 'collapsible', component: CollapsiblePage },
  { path: 'tabs', component: TabsPage },
  { path: 'dialog', component: DialogPage },
  { path: 'alert-dialog', component: AlertDialogPage },
  { path: 'sheet', component: SheetPage },
  { path: 'drawer', component: DrawerPage },
];
