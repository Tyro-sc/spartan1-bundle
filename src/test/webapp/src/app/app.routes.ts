import { Routes } from '@angular/router';
import { NativePage } from './pages/native-page';

export const routes: Routes = [
  { path: '', redirectTo: 'native', pathMatch: 'full' },
  { path: 'native', component: NativePage },
];
