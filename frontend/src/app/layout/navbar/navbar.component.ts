import { Component } from '@angular/core';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [RouterModule],
  template: `
    <nav>
      <a routerLink="/">Home</a>
      <a routerLink="/dashboard">Dashboard</a>
      <a routerLink="/stations">Stations</a>
      <a routerLink="/login">Login</a>
    </nav>
  `,
  styles: [`
    nav { padding: 1rem; background: #1976d2; }
    a { color: white; margin-right: 1rem; text-decoration: none; }
    a:hover { text-decoration: underline; }
  `]
})
export class NavbarComponent {}
