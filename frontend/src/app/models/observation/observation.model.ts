import { Station } from '../station/station.model';
import { Periode } from '../periode/periode.model';

export interface Observation {
  id_observation: number;
  id_station: number;
  id_periode: number;
  TM: number;
  TX: number;
  TN: number;
  TXAB: number;
  TNAB: number;
  RR: number;
  RRAB: number;
  NBJRR10: number;
  NBJGELEE: number;
  NBJTX30: number;
  NBJTX35: number;
  FXIAB: number;
  NBJFF16: number;
  INST: number;
  NBSIGMA80: number;
  NBJNEIG: number;
  UMM: number;
  ETP: number;
  GLOT: number;
  NBJGREL: number;
  NBJORAG: number;
  NBJBROU: number;
  station?: Station;
  periode?: Periode;
}
