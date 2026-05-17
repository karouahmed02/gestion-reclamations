import { Component, OnInit } from '@angular/core';
import { ReclamationService } from '../../services/reclamation.service';
import { ClientService } from '../../services/client.service';
import { AgentService } from '../../services/agent.service';
import { SuiviService } from '../../services/suivi.service';
import { Reclamation, Client, AgentSAV, StatutReclamation, SuiviReclamation } from '../../models/models';

@Component({
  selector: 'app-reclamations',
  templateUrl: './reclamations.component.html'
})
export class ReclamationsComponent implements OnInit {
  reclamations: Reclamation[] = [];
  filteredReclamations: Reclamation[] = [];
  clients: Client[] = [];
  agents: AgentSAV[] = [];
  showForm = false;
  showSuivi = false;
  showAffecter = false;
  editMode = false;
  message = '';
  messageType = '';
  filterStatut = '';
  selectedReclamation: Reclamation = { client: { nom:'',email:'',telephone:'' }, produit:'', statut:'OUVERTE', description:'' };
  suivis: SuiviReclamation[] = [];
  currentReclamationId: number | null = null;
  newSuivi = { message: '', action: '', employeId: null as number | null };
  selectedAgentId: number | null = null;

  statuts: StatutReclamation[] = ['OUVERTE', 'EN_COURS', 'RESOLUE', 'FERMEE'];
  statutColors: { [key: string]: string } = { OUVERTE: '#f59e0b', EN_COURS: '#3b82f6', RESOLUE: '#10b981', FERMEE: '#6b7280' };
  actions = ['Appel client', 'Email envoyé', 'Remboursement', 'Remplacement produit', 'Escalade', 'Clôture'];

  constructor(
    private reclamationService: ReclamationService,
    private clientService: ClientService,
    private agentService: AgentService,
    private suiviService: SuiviService
  ) {}

  ngOnInit() {
    this.load();
    this.clientService.getAll().subscribe(d => this.clients = d);
    this.agentService.getAll().subscribe(d => this.agents = d);
  }

  load() {
    this.reclamationService.getAll().subscribe(data => {
      this.reclamations = data;
      this.applyFilter();
    });
  }

  applyFilter() {
    this.filteredReclamations = this.filterStatut
      ? this.reclamations.filter(r => r.statut === this.filterStatut)
      : [...this.reclamations];
  }

  openAdd() {
    this.selectedReclamation = { client: { nom:'',email:'',telephone:'' }, produit:'', statut:'OUVERTE', description:'' };
    this.editMode = false; this.showForm = true;
  }

  openEdit(r: Reclamation) {
    this.selectedReclamation = { ...r, client: { ...r.client } };
    this.editMode = true; this.showForm = true;
  }

  save() {
    const op = this.editMode && this.selectedReclamation.id
      ? this.reclamationService.update(this.selectedReclamation.id, this.selectedReclamation)
      : this.reclamationService.create(this.selectedReclamation);
    op.subscribe({
      next: () => { this.showMessage(this.editMode ? 'Réclamation modifiée !' : 'Réclamation créée !', 'success'); this.load(); this.showForm = false; },
      error: (e) => this.showMessage(JSON.stringify(e.error) || 'Erreur', 'error')
    });
  }

  delete(id: number) {
    if (confirm('Supprimer cette réclamation ?')) {
      this.reclamationService.delete(id).subscribe({
        next: () => { this.showMessage('Supprimée !', 'success'); this.load(); },
        error: () => this.showMessage('Erreur suppression', 'error')
      });
    }
  }

  openAffecter(r: Reclamation) {
    this.currentReclamationId = r.id!;
    this.selectedAgentId = r.agent?.id || null;
    this.showAffecter = true;
  }

  affecter() {
    if (this.currentReclamationId && this.selectedAgentId) {
      this.reclamationService.affecterAgent(this.currentReclamationId, this.selectedAgentId).subscribe({
        next: () => { this.showMessage('Agent affecté !', 'success'); this.load(); this.showAffecter = false; },
        error: () => this.showMessage('Erreur affectation', 'error')
      });
    }
  }

  openSuivi(r: Reclamation) {
    this.currentReclamationId = r.id!;
    this.newSuivi = { message: '', action: '', employeId: null };
    this.suiviService.getByReclamation(r.id!).subscribe(s => this.suivis = s);
    this.showSuivi = true;
  }

  addSuivi() {
    if (!this.newSuivi.message || !this.newSuivi.action) return;
    const suivi: any = {
      message: this.newSuivi.message,
      action: this.newSuivi.action,
      reclamation: { id: this.currentReclamationId },
      employe: this.newSuivi.employeId ? { id: this.newSuivi.employeId } : null
    };
    this.suiviService.create(suivi).subscribe({
      next: () => {
        this.showMessage('Suivi ajouté !', 'success');
        this.suiviService.getByReclamation(this.currentReclamationId!).subscribe(s => this.suivis = s);
        this.newSuivi = { message: '', action: '', employeId: null };
      },
      error: () => this.showMessage('Erreur ajout suivi', 'error')
    });
  }

  changerStatut(id: number, statut: StatutReclamation) {
    this.reclamationService.changerStatut(id, statut).subscribe({
      next: () => { this.showMessage('Statut modifié !', 'success'); this.load(); },
      error: () => this.showMessage('Erreur', 'error')
    });
  }

  showMessage(msg: string, type: string) {
    this.message = msg; this.messageType = type;
    setTimeout(() => this.message = '', 3000);
  }
}
