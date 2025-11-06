import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Header } from './pages/header/header';
import { Footer } from './pages/footer/footer';
import { FranceMap } from './pages/france-map/france-map';
import { bootstrapApplication } from '@angular/platform-browser';
import { Router, NavigationEnd } from '@angular/router';
import { RouterModule } from '@angular/router';
import { HttpClientModule } from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { ApiService } from './services/api-service/api-service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [
    RouterModule,
    Header,
    Footer,
    HttpClientModule
  ],
  providers: [ApiService],
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.scss']
})
export class AppComponent {}
