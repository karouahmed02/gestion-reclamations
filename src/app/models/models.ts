export interface Client {
  id?: number;
  nom: string;
  email: string;
  telephone: string;
}

export interface AgentSAV {
  id?: number;
  nom: string;
  competence: string;
}

export type StatutReclamation = 'OUVERTE' | 'EN_COURS' | 'RESOLUE' | 'FERMEE';

export interface Reclamation {
  id?: number;
  client: Client;
  agent?: AgentSAV;
  produit: string;
  statut: StatutReclamation;
  description: string;
  date?: string;
  note?: number;
}

export interface SuiviReclamation {
  id?: number;
  message: string;
  reclamation: Reclamation;
  employe?: AgentSAV;
  action: string;
  date?: string;
}

export interface RapportSatisfaction {
  totalReclamations: number;
  reclamationsResolues: number;
  tauxResolution: number;
  moyenneNote: number;
  parStatut: { [key: string]: number };
}
