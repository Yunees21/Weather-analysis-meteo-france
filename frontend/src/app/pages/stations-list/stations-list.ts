import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { Station } from '../../models/station/station.model';
import { Observation } from '../../models/observation/observation.model';

import { ApiService } from '../../services/api-service/api-service';

import { forkJoin } from 'rxjs';

interface TempStats {
  moyenne?: number;
  min?: number;
  max?: number;
}


@Component({
  selector: 'app-stations-list',
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './stations-list.html',
  styleUrls: ['./stations-list.scss']
})
export class StationsList implements OnInit { 

  stations: Station[] = [];
  filteredStations: Station[] = [];
  statsMap: { [id: number]: TempStats } = {};
  displayedCount = 4;  // afficher seulement 4 au départ
  searchTerm = '';     // barre de recherche

  constructor(private api: ApiService, private cd: ChangeDetectorRef) {}

  ngOnInit(): void {
    this.api.getAllStations().subscribe({
      next: stations => {
        this.stations = stations;
        this.filteredStations = stations; // filtrage initial

        // charger les stats pour chaque station
        stations.forEach(station => {
          const id = station.idStation;
          if (id != null) {
            forkJoin({
              moyenne: this.api.getAverageTemperatureByStation(id),
              min: this.api.getMinTemperatureByStation(id),
              max: this.api.getMaxTemperatureByStation(id)
            }).subscribe({
              next: stats => {
                this.statsMap[id] = stats;
                this.cd.detectChanges();
              },
              error: () => {
                this.statsMap[id] = { moyenne: undefined, min: undefined, max: undefined };
              }
            });
          }
        });
      },
      error: err => console.error('getAllStations error:', err)
    });
  }

  getStats(idStation: number): TempStats {
    return this.statsMap[idStation] || { moyenne: undefined, min: undefined, max: undefined };
  }

  loadMore() {
    this.displayedCount += 4; // ajouter 4 stations à chaque clic
  }

  onSearch() {
    const term = this.searchTerm.toLowerCase();
    this.filteredStations = this.stations.filter(station =>
      station.nom.toLowerCase().includes(term) ||
      station.departement?.nom?.toLowerCase().includes(term)
    );
    this.displayedCount = 4; // reset affichage après filtrage
  }
}