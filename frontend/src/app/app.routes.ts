import { Routes } from '@angular/router';
import { StationsComponent } from './pages/stations/stations.component';
import { HomeComponent } from './pages/home/home.component';
import { LoginComponent } from './pages/login/login.component';
import { DashboardComponent } from './pages/dashboard/dashboard.component';

export const routes: Routes = [
  { path: '', component: HomeComponent },
  { path: 'dashboard', component: DashboardComponent },
  { path: 'stations', component: StationsComponent },
  { path: 'login', component: LoginComponent },
  { path: '**', redirectTo: '' }
];
