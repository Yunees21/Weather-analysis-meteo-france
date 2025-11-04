import { Component,AfterViewInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import * as L from 'leaflet';
import { Subscription } from 'rxjs';
import { HttpClientModule } from '@angular/common/http';
import { Router } from '@angular/router';



@Component({
  selector: 'app-france-map',
  standalone: true,
  imports: [CommonModule,HttpClientModule,],
  templateUrl: './france-map.html',
  styleUrl: './france-map.scss'
  
})
export class FranceMap   implements AfterViewInit, OnDestroy {

  private map!: L.Map;
  private dataSub!: Subscription;

  constructor(private http: HttpClient) {}

  ngAfterViewInit(): void {
    this.initMap();
    this.loadRegions();
  }

  private initMap(): void {
    this.map = L.map('map', { center: [46.6, 2.5], zoom: 5.3 });

    L.tileLayer('https://{s}.tile.openstreetmap.fr/osmfr/{z}/{x}/{y}.png', {
      attribution: '&copy; OpenStreetMap France'
    }).addTo(this.map);
  }

  private loadRegions(): void {
  this.dataSub = this.http.get<any>('assets/regions.geojson').subscribe({
    next: (data) => {
      const geojsonLayer = L.geoJSON(data, {
        style: {
          color: '#333',       // contour
          weight: 1.5,
          fillColor: '#ccc',   // remplissage neutre
          fillOpacity: 0.5
        }
      }).addTo(this.map);

      // Ajouter le nom de la région au centre de chaque polygone
      geojsonLayer.eachLayer((layer: any) => {
        if (layer.feature?.properties?.nom) {
          // Calculer le centre du polygone
          const center = layer.getBounds().getCenter();
          L.marker(center, {
            icon: L.divIcon({
              className: 'region-label',
              html: `<div>${layer.feature.properties.nom}</div>`,
              iconSize: [100, 20]
            }),
            interactive: false // le label ne capture pas les clics
          }).addTo(this.map);
        }
      });

    },
    error: (err) => console.error('❌ Erreur lors du chargement du GeoJSON', err)
  });
}


  ngOnDestroy(): void {
    this.dataSub?.unsubscribe();
    this.map?.remove();
  }
}