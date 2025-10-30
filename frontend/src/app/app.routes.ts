import { Routes } from '@angular/router';
import { StationsComponent } from './pages/stations/stations.component';
import { HomeComponent } from './pages/home/home.component';
import { LoginComponent } from './pages/login/login.component';
import { DashboardComponent } from './pages/dashboard/dashboard.component';
import { NgModule } from '@angular/core';
import { RouterModule} from '@angular/router'
import { StationsList } from './pages/stations-list/stations-list';
import { FranceMap } from './pages/france-map/france-map';
import { ObservationsStations } from './pages/observations-stations/observations-stations';
import { Register } from './pages/register/register';
import { Profil } from './pages/profil/profil';

export const routes: Routes = [
  { path: '', component: HomeComponent },
  { path: 'dash', component: DashboardComponent },
  { path: 'stations/:regionName', component: StationsComponent },
  { path: 'login', component: LoginComponent },
  { path: 'register', component: Register },
  { path: 'profil', component: Profil },
  { path: 'liststations', component: StationsList },
  { path: 'map', component: FranceMap },
  { path: 'station/:stationId', component: ObservationsStations },
    
  { path: '**', redirectTo: '' }
];
