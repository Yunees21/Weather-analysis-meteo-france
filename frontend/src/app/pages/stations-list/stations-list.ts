import { Component , OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import { STATIONS } from '../../models/donnee/donnee';
import { OBSERVATIONS } from '../../models/donnee/donnee';
import { RouterModule } from '@angular/router';
import { Station } from '../../models/station/station.model';
import { FormsModule } from '@angular/forms';
import { Observation } from '../../models/observation/observation.model';
@Component({
  selector: 'app-stations-list',
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './stations-list.html',
  styleUrl: './stations-list.scss'
})
export class StationsList implements OnInit { 

  stations: Station[] = [];
  observations: Observation[] = [];

  constructor() {}

  ngOnInit(): void {
    this.stations = STATIONS;
    this.observations = OBSERVATIONS;
  }

  getObservationForStation(stationId: number): Observation | null {
    return this.observations.find(obs => obs.id_station === stationId) || null;
  }

  getTempColor(temp: number): string {
    if (temp >= 35) return 'temp-red';
    if (temp >= 25) return 'temp-orange';
    return 'temp-blue';
  }

  getStationStatus(index: number): string {
    if (index % 3 === 0) return 'Active';
    if (index % 3 === 1) return 'Maintenance';
    return 'Inactive';
  }

  
}