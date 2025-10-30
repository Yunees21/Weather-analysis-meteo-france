import { Departement } from "../departement/departement.model";

export interface Station {
  id_station: number;
  num_poste: string;
  nom: string;
  latitude: number;
  longitude: number;
  altitude: number;
  id_departement: number;
  departement?: Departement;
}
