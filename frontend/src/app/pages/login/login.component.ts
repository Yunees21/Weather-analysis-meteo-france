import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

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
  
  utilisateurs: Utilisateur[] = [
    { nom: 'Dupont', prenom: 'Jean', email: 'jean.dupont@mail.com', motDePasse: '1234', commune: 'Dijon' }
  ];

  stations: Station[] = [
    { nom: 'Station Dijon', commune: 'Dijon', temperature: 18, humidite: 65, vent: 12, ensoleillement: 70 },
    { nom: 'Station Lyon', commune: 'Lyon', temperature: 20, humidite: 60, vent: 10, ensoleillement: 80 },
    { nom: 'Station Paris', commune: 'Paris', temperature: 22, humidite: 55, vent: 8, ensoleillement: 75 },
    { nom: 'Station Marseille', commune: 'Marseille', temperature: 25, humidite: 50, vent: 15, ensoleillement: 90 },
    { nom: 'Station Bordeaux', commune: 'Bordeaux', temperature: 19, humidite: 70, vent: 11, ensoleillement: 65 }
  ];

  
  email: string = '';
  motDePasse: string = '';
  userExists: boolean | null = null;
  currentUser: Utilisateur | null = null;
  erreur: string | null = null;

  
  nouveauUser: Utilisateur = { nom: '', prenom: '', email: '', motDePasse: '', telephone: '', adresse: '', commune: '' };

  
  stationTrouvee: Station | null = null;

  
  verifierUser() {
    const user = this.utilisateurs.find(u => u.email.toLowerCase() === this.email.toLowerCase() && u.motDePasse === this.motDePasse);
    if (user) {
      this.userExists = true;
      this.currentUser = user;
      this.trouverStation(user.commune);
      this.erreur = null;
    } else {
      this.userExists = false;
    }
  }

  
  creerUser() {
    this.nouveauUser.email = this.email;
    this.utilisateurs.push({ ...this.nouveauUser });
    this.currentUser = { ...this.nouveauUser };
    this.userExists = true;
    this.trouverStation(this.nouveauUser.commune);
  }

  
  trouverStation(commune: string) {
    const station = this.stations.find(s => s.commune.toLowerCase() === commune.toLowerCase());
    this.stationTrouvee = station || null;
  }
}
