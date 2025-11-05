import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Station } from '../models/station/station.model';
import { Region } from '../models/region/region.model';
import { Observation } from '../models/observation/observation.model';
import { Periode } from '../models/periode/periode.model';
import { Utilisateur } from '../models/utilisateur/utilisateur.model';

@Injectable({
  providedIn: 'root'
})
export class Api {

private baseUrl = '';


  constructor(private http: HttpClient) {}

  // ===================== STATIONS =====================
 getAllStations(): Observable<Station[]> {
  return this.http.get<Station[]>(`${this.baseUrl}/stations`);

}

  getStationById(id: number): Observable<Station> {
    return this.http.get<Station>(`${this.baseUrl}/stations/${id}`);
  }

  // ===================== REGIONS =====================
  getAllRegions(): Observable<Region[]> {
    return this.http.get<Region[]>(`${this.baseUrl}/region`);
  }

  getRegionById(id: number): Observable<Region> {
    return this.http.get<Region>(`${this.baseUrl}/region/${id}`);
  }

  getRegionByName(name: string): Observable<Region> {
    return this.http.get<Region>(`${this.baseUrl}/region/name/${name}`);
  }

  getDepartementsByRegion(id: number): Observable<any> {
    return this.http.get(`${this.baseUrl}/region/departements/${id}`);
  }

  // ===================== OBSERVATIONS =====================
  getObservationById(id: number): Observable<Observation> {
    return this.http.get<Observation>(`${this.baseUrl}/observations/${id}`);
  }

  getObservationsByStation(idStation: number): Observable<Observation[]> {
    return this.http.get<Observation[]>(`${this.baseUrl}/observations/station/${idStation}`);
  }

  getObservationsByPeriode(idPeriode: number): Observable<Observation[]> {
    return this.http.get<Observation[]>(`${this.baseUrl}/observations/periode/${idPeriode}`);
  }

  getObservationsByStationAndPeriode(idStation: number, idPeriode: number): Observable<Observation> {
    return this.http.get<Observation>(`${this.baseUrl}/observations/station/${idStation}/periode/${idPeriode}`);
  }

  // Statistiques
  getAverageTemperatureByStation(idStation: number): Observable<number> {
    return this.http.get<number>(`${this.baseUrl}/observations/station/${idStation}/moyennetemperature/moyenne`);
  }

  getMaxTemperatureByStation(idStation: number): Observable<number> {
    return this.http.get<number>(`${this.baseUrl}/observations/station/${idStation}/moyennetemperature/maximal`);
  }

  getMinTemperatureByStation(idStation: number): Observable<number> {
    return this.http.get<number>(`${this.baseUrl}/observations/station/${idStation}/moyennetemperature/minimal`);
  }

  // ===================== UTILISATEURS =====================
  getAllUtilisateurs(): Observable<Utilisateur[]> {
    return this.http.get<Utilisateur[]>(`${this.baseUrl}/utilisateurs`);
  }

  getUtilisateurById(id: number): Observable<Utilisateur> {
    return this.http.get<Utilisateur>(`${this.baseUrl}/utilisateurs/${id}`);
  }

  addUtilisateur(utilisateur: Utilisateur): Observable<Utilisateur> {
    return this.http.post<Utilisateur>(`${this.baseUrl}/utilisateurs`, utilisateur);
  }

  updateUtilisateur(id: number, utilisateur: Utilisateur): Observable<Utilisateur> {
    return this.http.put<Utilisateur>(`${this.baseUrl}/utilisateurs/${id}`, utilisateur);
  }

  deleteUtilisateur(id: number): Observable<any> {
    return this.http.delete(`${this.baseUrl}/utilisateurs/${id}`);
  }
}