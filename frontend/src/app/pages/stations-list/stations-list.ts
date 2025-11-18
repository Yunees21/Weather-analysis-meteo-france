import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { Station } from '../../models/station/station.model';
import { ApiService } from '../../services/api-service/api-service';
import { forkJoin } from 'rxjs';

interface TempStats {
  moyenne?: number;
  min?: number;
  max?: number;
}

@Component({
  selector: 'app-stations-list',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './stations-list.html',
  styleUrls: ['./stations-list.scss']
})
export class StationsList implements OnInit { 

  stations: Station[] = [];
  filteredStations: Station[] = [];
  statsMap: { [id: number]: TempStats } = {};
  displayedCount = 4;
  searchTerm = '';

  constructor(private api: ApiService, private cd: ChangeDetectorRef) {}

  ngOnInit(): void {
    this.api.getAllStations().subscribe({
      next: stations => {
        this.stations = stations;
        this.filteredStations = stations;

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
    return this.statsMap[idStation] ?? {};
  }

  loadMore() {
    this.displayedCount += 4;
  }

  normalize(str: string = ''): string {
    return str.normalize('NFD').replace(/[\u0300-\u036f]/g, '').toLowerCase();
  }

  onSearch() {
    const term = this.normalize(this.searchTerm);

    if (!term.trim()) {
      this.filteredStations = this.stations;
      this.displayedCount = 4;
      return;
    }

    this.filteredStations = this.stations.filter(station =>
      this.normalize(station.nom).includes(term) ||
      this.normalize(station.departement?.nom).includes(term) ||
      this.normalize(station.departement?.region?.nom).includes(term)
    );

    this.displayedCount = this.filteredStations.length;
  }
}
