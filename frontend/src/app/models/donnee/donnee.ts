import { Region } from '../region/region.model';
import { Departement } from '../departement/departement.model';
import { Station } from '../station/station.model';
import { Periode } from '../periode/periode.model';
import { Observation } from '../observation/observation.model';


// ----------------- REGIONS -----------------
export const REGIONS: Region[] = [
  { id_region: 1, nom: 'Île-de-France' },
  { id_region: 2, nom: 'Bretagne' },
  { id_region: 3, nom: 'Provence-Alpes-Côte d’Azur' },
  { id_region: 4, nom: 'Nouvelle-Aquitaine' },
  { id_region: 5, nom: 'Occitanie' },
  { id_region: 6, nom: 'Grand Est' },
  { id_region: 7, nom: 'Hauts-de-France' },
  { id_region: 8, nom: 'Normandie' },
  { id_region: 9, nom: 'Pays de la Loire' },
  { id_region: 10, nom: 'Centre-Val de Loire' },
  { id_region: 11, nom: 'Auvergne-Rhône-Alpes' },
  { id_region: 12, nom: 'Bourgogne-Franche-Comté' },
  { id_region: 13, nom: 'Corse' },
  { id_region: 14, nom: 'Guyane' },
  { id_region: 15, nom: 'Martinique' },
  { id_region: 16, nom: 'Guadeloupe' },
  { id_region: 17, nom: 'Réunion' },
  { id_region: 18, nom: 'Mayotte' },
  { id_region: 19, nom: 'Saint-Pierre-et-Miquelon' },
  { id_region: 20, nom: 'Nouvelle-Calédonie' },
];

// ----------------- DEPARTEMENTS -----------------
export const DEPARTEMENTS: Departement[] = [
  { id_departement: 75, nom: 'Paris', id_region: 1, region: REGIONS[0] },
  { id_departement: 92, nom: 'Hauts-de-Seine', id_region: 1, region: REGIONS[0] },
  { id_departement: 29, nom: 'Finistère', id_region: 2, region: REGIONS[1] },
  { id_departement: 35, nom: 'Ille-et-Vilaine', id_region: 2, region: REGIONS[1] },
  { id_departement: 13, nom: 'Bouches-du-Rhône', id_region: 3, region: REGIONS[2] },
  { id_departement: 6, nom: 'Alpes-Maritimes', id_region: 3, region: REGIONS[2] },
  { id_departement: 33, nom: 'Gironde', id_region: 4, region: REGIONS[3] },
  { id_departement: 31, nom: 'Haute-Garonne', id_region: 5, region: REGIONS[4] },
  { id_departement: 67, nom: 'Bas-Rhin', id_region: 6, region: REGIONS[5] },
  { id_departement: 59, nom: 'Nord', id_region: 7, region: REGIONS[6] },
  { id_departement: 14, nom: 'Calvados', id_region: 8, region: REGIONS[7] },
  { id_departement: 44, nom: 'Loire-Atlantique', id_region: 9, region: REGIONS[8] },
  { id_departement: 45, nom: 'Loiret', id_region: 10, region: REGIONS[9] },
  { id_departement: 69, nom: 'Rhône', id_region: 11, region: REGIONS[10] },
  { id_departement: 21, nom: 'Côte-d’Or', id_region: 12, region: REGIONS[11] },
  { id_departement: 2, nom: 'Corse-du-Sud', id_region: 13, region: REGIONS[12] },
  { id_departement: 973, nom: 'Guyane', id_region: 14, region: REGIONS[13] },
  { id_departement: 972, nom: 'Martinique', id_region: 15, region: REGIONS[14] },
  { id_departement: 971, nom: 'Guadeloupe', id_region: 16, region: REGIONS[15] },
  { id_departement: 974, nom: 'Réunion', id_region: 17, region: REGIONS[16] },
];

// ----------------- STATIONS -----------------
export const STATIONS: Station[] = Array.from({ length: 20 }).map((_, i) => ({
  id_station: i + 1,
  num_poste: `ST00${i + 1}`,
  nom: `Station ${i + 1}`,
  id_departement: DEPARTEMENTS[i % DEPARTEMENTS.length].id_departement,
  latitude: 43 + Math.random() * 10,
  longitude: 2 + Math.random() * 10,
  altitude: Math.floor(Math.random() * 500),
  departement: DEPARTEMENTS[i % DEPARTEMENTS.length],
}));

// ----------------- PERIODES -----------------
export const PERIODES: Periode[] = Array.from({ length: 20 }).map((_, i) => ({
  id_periode: i + 1,
  date_debut: new Date(2025, i % 12, 1),
  date_fin: new Date(2025, i % 12, 28),
}));

// ----------------- OBSERVATIONS -----------------
export const OBSERVATIONS: Observation[] = Array.from({ length: 20 }).map((_, i) => ({
  id_observation: i + 1,
  id_station: STATIONS[i % STATIONS.length].id_station,
  id_periode: PERIODES[i % PERIODES.length].id_periode,
  TM: 20 + Math.floor(Math.random() * 15),
  TX: 25 + Math.floor(Math.random() * 15),
  TN: 15 + Math.floor(Math.random() * 10),
  TXAB: 30 + Math.floor(Math.random() * 10),
  TNAB: 10 + Math.floor(Math.random() * 5),
  RR: Math.floor(Math.random() * 100),
  RRAB: Math.floor(Math.random() * 150),
  NBJRR10: Math.floor(Math.random() * 10),
  NBJGELEE: Math.floor(Math.random() * 5),
  NBJTX30: Math.floor(Math.random() * 5),
  NBJTX35: Math.floor(Math.random() * 3),
  FXIAB: Math.floor(Math.random() * 20),
  NBJFF16: Math.floor(Math.random() * 5),
  INST: Math.floor(Math.random() * 12),
  NBSIGMA80: Math.floor(Math.random() * 5),
  NBJNEIG: Math.floor(Math.random() * 2),
  UMM: Math.floor(Math.random() * 100),
  ETP: Math.floor(Math.random() * 10),
  GLOT: Math.floor(Math.random() * 25),
  NBJGREL: Math.floor(Math.random() * 3),
  NBJORAG: Math.floor(Math.random() * 4),
  NBJBROU: Math.floor(Math.random() * 3),
}));
