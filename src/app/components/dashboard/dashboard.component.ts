import { Component, OnInit } from '@angular/core';
import { ReclamationService } from '../../services/reclamation.service';
import { ClientService } from '../../services/client.service';
import { AgentService } from '../../services/agent.service';
import { RapportSatisfaction } from '../../models/models';

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html'
})
export class DashboardComponent implements OnInit {
  rapport: RapportSatisfaction | null = null;
  totalClients = 0;
  totalAgents = 0;
  loading = true;

  statutLabels: { [key: string]: string } = {
    OUVERTE: 'Ouverte', EN_COURS: 'En cours', RESOLUE: 'Résolue', FERMEE: 'Fermée'
  };
  statutColors: { [key: string]: string } = {
    OUVERTE: '#f59e0b', EN_COURS: '#3b82f6', RESOLUE: '#10b981', FERMEE: '#6b7280'
  };

  constructor(
    private reclamationService: ReclamationService,
    private clientService: ClientService,
    private agentService: AgentService
  ) {}

  ngOnInit() {
    this.reclamationService.getRapport().subscribe(r => { this.rapport = r; this.loading = false; });
    this.clientService.getAll().subscribe(c => this.totalClients = c.length);
    this.agentService.getAll().subscribe(a => this.totalAgents = a.length);
  }

  getStatutEntries() {
    if (!this.rapport) return [];
    return Object.entries(this.rapport.parStatut);
  }

  getStars(note: number): string {
    return '★'.repeat(Math.round(note)) + '☆'.repeat(5 - Math.round(note));
  }
}
