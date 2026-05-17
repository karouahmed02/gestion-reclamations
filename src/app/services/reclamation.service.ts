import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Reclamation, RapportSatisfaction, StatutReclamation } from '../models/models';
import { environment } from '../../environments/environment';

@Injectable({ providedIn: 'root' })
export class ReclamationService {
  private url = `${environment.apiUrl}/reclamations`;
  constructor(private http: HttpClient) {}
  getAll(): Observable<Reclamation[]> { return this.http.get<Reclamation[]>(this.url); }
  getById(id: number): Observable<Reclamation> { return this.http.get<Reclamation>(`${this.url}/${id}`); }
  getByStatut(statut: StatutReclamation): Observable<Reclamation[]> { return this.http.get<Reclamation[]>(`${this.url}/statut/${statut}`); }
  getByClient(clientId: number): Observable<Reclamation[]> { return this.http.get<Reclamation[]>(`${this.url}/client/${clientId}`); }
  create(r: Reclamation): Observable<Reclamation> { return this.http.post<Reclamation>(this.url, r); }
  update(id: number, r: Reclamation): Observable<Reclamation> { return this.http.put<Reclamation>(`${this.url}/${id}`, r); }
  delete(id: number): Observable<void> { return this.http.delete<void>(`${this.url}/${id}`); }
  affecterAgent(reclamationId: number, agentId: number): Observable<Reclamation> {
    return this.http.put<Reclamation>(`${this.url}/${reclamationId}/affecter/${agentId}`, {});
  }
  changerStatut(id: number, statut: StatutReclamation): Observable<Reclamation> {
    return this.http.put<Reclamation>(`${this.url}/${id}/statut/${statut}`, {});
  }
  getRapport(): Observable<RapportSatisfaction> { return this.http.get<RapportSatisfaction>(`${this.url}/rapport`); }
}
