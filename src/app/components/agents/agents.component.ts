import { Component, OnInit } from '@angular/core';
import { AgentService } from '../../services/agent.service';
import { AgentSAV } from '../../models/models';

@Component({
  selector: 'app-agents',
  templateUrl: './agents.component.html'
})
export class AgentsComponent implements OnInit {
  agents: AgentSAV[] = [];
  showForm = false;
  editMode = false;
  selectedAgent: AgentSAV = { nom: '', competence: '' };
  message = '';
  messageType = '';

  competences = ['Technique', 'Livraison', 'Facturation', 'Qualité', 'Commercial', 'Autre'];

  constructor(private agentService: AgentService) {}

  ngOnInit() { this.load(); }

  load() { this.agentService.getAll().subscribe(data => this.agents = data); }

  openAdd() {
    this.selectedAgent = { nom: '', competence: '' };
    this.editMode = false;
    this.showForm = true;
  }

  openEdit(a: AgentSAV) {
    this.selectedAgent = { ...a };
    this.editMode = true;
    this.showForm = true;
  }

  save() {
    if (this.editMode && this.selectedAgent.id) {
      this.agentService.update(this.selectedAgent.id, this.selectedAgent).subscribe({
        next: () => { this.showMessage('Agent modifié !', 'success'); this.load(); this.showForm = false; },
        error: () => this.showMessage('Erreur lors de la modification', 'error')
      });
    } else {
      this.agentService.create(this.selectedAgent).subscribe({
        next: () => { this.showMessage('Agent créé !', 'success'); this.load(); this.showForm = false; },
        error: () => this.showMessage('Erreur lors de la création', 'error')
      });
    }
  }

  delete(id: number) {
    if (confirm('Supprimer cet agent ?')) {
      this.agentService.delete(id).subscribe({
        next: () => { this.showMessage('Agent supprimé !', 'success'); this.load(); },
        error: () => this.showMessage('Erreur lors de la suppression', 'error')
      });
    }
  }

  showMessage(msg: string, type: string) {
    this.message = msg; this.messageType = type;
    setTimeout(() => this.message = '', 3000);
  }
}
