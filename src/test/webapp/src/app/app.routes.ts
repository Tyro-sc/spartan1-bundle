import { Routes } from '@angular/router';
import { CheckboxPage } from './pages/checkbox-page';
import { NativePage } from './pages/native-page';

export const routes: Routes = [
  { path: '', redirectTo: 'native', pathMatch: 'full' },
  { path: 'native', component: NativePage },
  { path: 'checkbox', component: CheckboxPage },
];
