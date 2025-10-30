import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { CommonModule } from '@angular/common';
import { STATIONS, OBSERVATIONS, DEPARTEMENTS, REGIONS } from '../../models/donnee/donnee';


@Component({
  selector: 'app-observations-stations',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './observations-stations.html',
  styleUrl: './observations-stations.scss'
})
export class ObservationsStations implements OnInit {
  stationId!: number;
  station: any;
  observation: any;
  departementName!: string;
  regionName!: string;

  generalMetrics: any[] = [];
  eventMetrics: any[] = [];
  energyMetrics: any[] = [];

  constructor(private route: ActivatedRoute) {
    this.route.params.subscribe(params => {
      this.stationId = +params['stationId'];
      this.loadData();
    });
  }

  ngOnInit(): void {}

  private loadData(): void {
    this.station = STATIONS.find(s => s.id_station === this.stationId);
    this.observation = OBSERVATIONS.find(o => o.id_station === this.stationId);

    const dep = DEPARTEMENTS.find(d => d.id_departement === this.station?.id_departement);
    this.departementName = dep?.nom || '';
    const region = REGIONS.find(r => r.id_region === dep?.id_region);
    this.regionName = region?.nom || '';

    if(this.observation) {
      this.generalMetrics = [
        { label: 'Température moyenne', value: this.observation.TM + ' °C', colorClass: this.getTempColor(this.observation.TM) },
        { label: 'Température maximale', value: this.observation.TX + ' °C', colorClass: this.getTempColor(this.observation.TX) },
        { label: 'Température minimale', value: this.observation.TN + ' °C', colorClass: this.getTempColor(this.observation.TN) },
        { label: 'Température maximale absolue', value: this.observation.TXAB + ' °C', colorClass: this.getTempColor(this.observation.TXAB) },
        { label: 'Température minimale absolue', value: this.observation.TNAB + ' °C', colorClass: this.getTempColor(this.observation.TNAB) },
        { label: 'Humidité moyenne', value: this.observation.UMM + ' %', colorClass: 'metric-value' }
      ];

      this.eventMetrics = [
        { label: 'Précipitations totales', value: this.observation.RR + ' mm' },
        { label: 'Précipitations absolues', value: this.observation.RRAB + ' mm' },
        { label: 'Jours avec pluie ≥10mm', value: this.observation.NBJRR10 },
        { label: 'Jours de gelées', value: this.observation.NBJGELEE },
        { label: 'Jours avec TX ≥30°C', value: this.observation.NBJTX30 },
        { label: 'Jours avec TX ≥35°C', value: this.observation.NBJTX35 },
        { label: 'Vitesse maximale du vent', value: this.observation.FXIAB + ' m/s' },
        { label: 'Jours avec vent ≥16 m/s', value: this.observation.NBJFF16 },
        { label: 'Jours instables', value: this.observation.NBSIGMA80 },
        { label: 'Jours avec neige', value: this.observation.NBJNEIG },
        { label: 'Jours avec grêle', value: this.observation.NBJGREL },
        { label: 'Jours avec orages', value: this.observation.NBJORAG },
        { label: 'Jours avec brouillard', value: this.observation.NBJBROU }
      ];

      this.energyMetrics = [
        { label: 'Ensoleillement instantané', value: this.observation.INST },
        { label: 'Évapotranspiration potentielle', value: this.observation.ETP },
        { label: 'Rayonnement global', value: this.observation.GLOT }
      ];
    }
  }

  getTempColor(temp: number): string {
    if(temp >= 35) return 'temp-red';
    if(temp >= 25) return 'temp-orange';
    return 'temp-blue';
  }
}