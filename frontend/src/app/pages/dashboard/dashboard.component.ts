import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

interface Station {
  nom: string;
  temperature: number;
  humidite: number;
  vent: number;
  ensoleillement: number;
}

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.scss']
})
export class DashboardComponent {
  stations: Station[] = [
    { nom: 'Dijon', temperature: 18, humidite: 65, vent: 12, ensoleillement: 70 },
    { nom: 'Lyon', temperature: 20, humidite: 60, vent: 10, ensoleillement: 80 },
    { nom: 'Paris', temperature: 22, humidite: 55, vent: 8, ensoleillement: 75 },
    { nom: 'Marseille', temperature: 25, humidite: 50, vent: 15, ensoleillement: 90 },
    { nom: 'Bordeaux', temperature: 19, humidite: 70, vent: 11, ensoleillement: 65 },
  ];

  
  get temperatureMoyenne(): number {
    return Math.round(this.stations.reduce((sum, s) => sum + s.temperature, 0) / this.stations.length);
  }

  get humiditeMoyenne(): number {
    return Math.round(this.stations.reduce((sum, s) => sum + s.humidite, 0) / this.stations.length);
  }

  get ventMoyen(): number {
    return Math.round(this.stations.reduce((sum, s) => sum + s.vent, 0) / this.stations.length);
  }
}
