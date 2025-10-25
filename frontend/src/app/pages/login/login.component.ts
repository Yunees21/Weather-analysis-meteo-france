import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

interface Utilisateur {
  nom: string;
  prenom: string;
  email: string;
  motDePasse: string;
  telephone?: string;
  adresse?: string;
  commune: string;
}

interface Station {
  nom: string;
  commune: string;
  temperature: number;
  humidite: number;
  vent: number;
  ensoleillement: number;
}

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss']
})
export class LoginComponent {
  
   constructor(private router: Router) {}

  goToLogin() {
    this.router.navigate(['/register']);
  }

}