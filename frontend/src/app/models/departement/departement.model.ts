import { Region } from "../region/region.model";
export interface Departement {
  id_departement: number;
  nom: string;
  id_region: number;
  region?: Region; 
}
