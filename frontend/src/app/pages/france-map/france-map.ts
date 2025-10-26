import { Component,AfterViewInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import * as L from 'leaflet';
import { Subscription } from 'rxjs';
import { HttpClientModule } from '@angular/common/http';
import { REGIONS, DEPARTEMENTS, STATIONS, OBSERVATIONS } from '../../models/donnee/donnee'
import { Router } from '@angular/router';



@Component({
  selector: 'app-france-map',
  standalone: true,
  imports: [CommonModule,HttpClientModule,],
  templateUrl: './france-map.html',
  styleUrl: './france-map.scss'
  
})
export class FranceMap  implements AfterViewInit, OnDestroy {

  
  private map!: L.Map;
  private dataSub!: Subscription;

  constructor(private http: HttpClient, private router: Router) {}

  ngAfterViewInit(): void {
    this.initMap();
    this.loadRegions();
    this.addLegend();
  }

  private initMap(): void {
    this.map = L.map('map', { center: [46.6, 2.5], zoom: 5.3 });
    L.tileLayer('https://{s}.tile.openstreetmap.fr/osmfr/{z}/{x}/{y}.png', {
      attribution: '&copy; OpenStreetMap France'
    }).addTo(this.map);
  }

  /** 🔥 Couleur selon la température moyenne */
  private getColorByTemperature(temp: number): string {
    if (temp < 20) return '#4a90e2';     // Bleu
    if (temp < 25) return '#4caf50';     // Vert
    if (temp < 30) return '#ffc107';     // Orange
    return '#f44336';                    // Rouge
  }

  /** 📊 Calculer la moyenne des TM par région */
  private getAverageTempByRegion(): Record<string, number> {
    const regionTemps: Record<string, { sum: number; count: number }> = {};

    OBSERVATIONS.forEach(obs => {
      const station = STATIONS.find(s => s.id_station === obs.id_station);
      const departement = DEPARTEMENTS.find(d => d.id_departement === station?.id_departement);
      const region = REGIONS.find(r => r.id_region === departement?.id_region);

      if (region) {
        if (!regionTemps[region.nom]) regionTemps[region.nom] = { sum: 0, count: 0 };
        regionTemps[region.nom].sum += obs.TM;
        regionTemps[region.nom].count += 1;
      }
    });

    const avgTemps: Record<string, number> = {};
    for (const regionName in regionTemps) {
      const { sum, count } = regionTemps[regionName];
      avgTemps[regionName] = sum / count;
    }

    return avgTemps;
  }

  /** 🗺️ Charger les régions et les colorer selon la température moyenne */
  private loadRegions(): void {
  const avgTemps = this.getAverageTempByRegion();

  this.dataSub = this.http.get<any>('assets/regions.geojson').subscribe({
    next: (data) => {
      const geojsonLayer = L.geoJSON(data, {
        style: (feature: any) => {
          const regionName = feature.properties?.nom;
          const temp = avgTemps[regionName] || 20;
          const fillColor = this.getColorByTemperature(temp);
          return { color: '#333', weight: 1.5, fillColor, fillOpacity: 0.7 };
        },
        onEachFeature: (feature: any, layer: any) => {
          const regionName = feature.properties?.nom;
          const temp = avgTemps[regionName]?.toFixed(1) || 'N/A';
          layer.bindPopup(`<b>${regionName}</b><br>Température moyenne : ${temp} °C`);

          layer.on({
          mouseover: (e: L.LeafletMouseEvent) => e.target.setStyle({ fillOpacity: 0.9 }),
          mouseout: (e: L.LeafletMouseEvent) => geojsonLayer.resetStyle(e.target),
          click: (e: L.LeafletMouseEvent) => {
    const regionName = feature.properties?.nom;
    this.router.navigate(['/stations', regionName]);
  }
});

        }
      });

      geojsonLayer.addTo(this.map);
    },
    error: (err) => console.error('❌ Erreur lors du chargement du GeoJSON', err)
  });
}

  ngOnDestroy(): void {
    this.dataSub?.unsubscribe();
    this.map?.remove();
  }

  /** 📝 Ajouter une légende pour expliquer les couleurs */
private addLegend(): void {
  const legend = (L.control as any)({ position: 'bottomright' });


  legend.onAdd = () => {
    const div = L.DomUtil.create('div', 'info legend');
    const grades = ['< 20°C', '20–25°C', '25–30°C', '≥ 30°C'];
    const colors = ['#4a90e2', '#4caf50', '#ffc107', '#f44336'];

    let labels = '<h4>Température moyenne</h4>';
    for (let i = 0; i < grades.length; i++) {
      labels +=
        `<i style="background:${colors[i]}; width:18px; height:18px; display:inline-block; margin-right:6px;"></i>` +
        grades[i] + '<br>';
    }

    div.innerHTML = labels;
    div.style.backgroundColor = 'white';
    div.style.padding = '8px';
    div.style.borderRadius = '6px';
    div.style.boxShadow = '0 0 15px rgba(0,0,0,0.2)';
    return div;
  };

  legend.addTo(this.map);
}


}