import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { BrowserModule } from '@angular/platform-browser';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { RouterModule } from '@angular/router';
import { MatToolbarModule } from '@angular/material/toolbar';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { FormsModule } from '@angular/forms';


@Component({
  selector: 'app-header',
  imports: [RouterModule,
    MatToolbarModule,
    MatIconModule,
    MatButtonModule,
    FormsModule],
  templateUrl: './header.html',
  styleUrl: './header.scss'
})
export class Header {

    menuOpen = false;
  searchQuery = '';

  constructor(private router: Router) {}

  navigateTo(path: string): void {
    this.router.navigate([path]);
    this.menuOpen = false;
  }

  toggleMenu(): void {
    this.menuOpen = !this.menuOpen;
  }

  onSearch(): void {
    if (this.searchQuery.trim()) {
      // Exemple : naviguer vers une page de recherche ou filtrer les stations
      this.router.navigate([''], { queryParams: { q: this.searchQuery } });
      this.router.navigate(['/liststations'], { queryParams: { q: this.searchQuery } });
      this.router.navigate(['/map'], { queryParams: { q: this.searchQuery } });
      this.router.navigate(['/login'], { queryParams: { q: this.searchQuery } });
    }
  }
}