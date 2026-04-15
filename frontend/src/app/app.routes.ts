import { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: 'clients',
    loadComponent: () =>
      import('./pages/clients/clients.page').then(m => m.ClientsPage)
  },
  {
    path: '',
    redirectTo: 'clients',
    pathMatch: 'full'
  }
];
