import { Component , OnInit} from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { CommonModule } from '@angular/common';
import { REGIONS, DEPARTEMENTS, STATIONS } from '../../models/donnee/donnee';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-stations',
  standalone: true,
  imports: [CommonModule,RouterModule], 
  templateUrl: './stations.component.html',
  styleUrls: ['./stations.component.scss']
})
export class StationsComponent implements OnInit {
  regionName!: string;
  stationsRegion: any[] = [];
  departements = DEPARTEMENTS; 

  constructor(private route: ActivatedRoute) {
    this.route.params.subscribe(params => {
      this.regionName = params['regionName'];
      this.loadStations();
    });
  }

  ngOnInit(): void {}

  private loadStations(): void {
    const region = REGIONS.find(r => r.nom === this.regionName);
    if (!region) return;

    const deps = this.departements.filter(d => d.id_region === region.id_region);
    this.stationsRegion = STATIONS.filter(s =>
      deps.some(d => d.id_departement === s.id_departement)
    );
  }

  getDepartementName(id_departement: number): string {
    const dep = this.departements.find(d => d.id_departement === id_departement);
    return dep ? dep.nom : 'Département inconnu';
  }

  // Données visuelles aléatoires pour la présentation
  getRandomTemp(): number {
    return Math.round(Math.random() * (38 - 18) + 18);
  }

  getRandomHumidity(): number {
    return Math.round(Math.random() * (95 - 40) + 40);
  }
}