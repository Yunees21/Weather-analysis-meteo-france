import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common'; 
import { FormsModule } from '@angular/forms';   

interface Station {
  name: string;
  region: string;
  department: string;
  temperature: number;
  humidity: number;
}

@Component({
  selector: 'app-stations',
  standalone: true,
  imports: [CommonModule, FormsModule], 
  templateUrl: './stations.component.html',
  styleUrls: ['./stations.component.scss']
})
export class StationsComponent implements OnInit {
  regions: string[] = ['Auvergne-Rhône-Alpes', 'Île-de-France', 'Provence-Alpes-Côte d’Azur', 'Nouvelle-Aquitaine'];
  departments: string[] = ['Dijon', 'Lyon', 'Paris', 'Marseille', 'Bordeaux'];

  stations: Station[] = [
    { name: 'Station Dijon', region: 'Bourgogne-Franche-Comté', department: 'Dijon', temperature: 18, humidity: 65 },
    { name: 'Station Lyon', region: 'Auvergne-Rhône-Alpes', department: 'Lyon', temperature: 20, humidity: 60 },
    { name: 'Station Paris', region: 'Île-de-France', department: 'Paris', temperature: 22, humidity: 55 },
    { name: 'Station Marseille', region: 'Provence-Alpes-Côte d’Azur', department: 'Marseille', temperature: 25, humidity: 50 },
    { name: 'Station Bordeaux', region: 'Nouvelle-Aquitaine', department: 'Bordeaux', temperature: 19, humidity: 70 }
  ];

  selectedRegion: string = '';
  selectedDepartment: string = '';
  filteredStations: Station[] = [];

  ngOnInit(): void {
    this.filteredStations = this.stations;
  }

  filterStations() {
    this.filteredStations = this.stations.filter(station => {
      return (!this.selectedRegion || station.region === this.selectedRegion)
          && (!this.selectedDepartment || station.department === this.selectedDepartment);
    });
  }

  clearFilters() {
    this.selectedRegion = '';
    this.selectedDepartment = '';
    this.filterStations();
  }

  selectStation(station: Station) {
    alert(`Station sélectionnée : ${station.name}\nTempérature : ${station.temperature}°C\nHumidité : ${station.humidity}%`);
  }
}
