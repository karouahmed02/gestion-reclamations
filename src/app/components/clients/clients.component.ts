import { Component, OnInit } from '@angular/core';
import { ClientService } from '../../services/client.service';
import { Client } from '../../models/models';

@Component({
  selector: 'app-clients',
  templateUrl: './clients.component.html'
})
export class ClientsComponent implements OnInit {
  clients: Client[] = [];
  showForm = false;
  editMode = false;
  selectedClient: Client = { nom: '', email: '', telephone: '' };
  message = '';
  messageType = '';

  constructor(private clientService: ClientService) {}

  ngOnInit() { this.load(); }

  load() {
    this.clientService.getAll().subscribe(data => this.clients = data);
  }

  openAdd() {
    this.selectedClient = { nom: '', email: '', telephone: '' };
    this.editMode = false;
    this.showForm = true;
  }

  openEdit(c: Client) {
    this.selectedClient = { ...c };
    this.editMode = true;
    this.showForm = true;
  }

  save() {
    if (this.editMode && this.selectedClient.id) {
      this.clientService.update(this.selectedClient.id, this.selectedClient).subscribe({
        next: () => { this.showMessage('Client modifié avec succès !', 'success'); this.load(); this.showForm = false; },
        error: (e) => this.showMessage(e.error?.email || 'Erreur lors de la modification', 'error')
      });
    } else {
      this.clientService.create(this.selectedClient).subscribe({
        next: () => { this.showMessage('Client créé avec succès !', 'success'); this.load(); this.showForm = false; },
        error: (e) => this.showMessage(e.error?.email || 'Erreur lors de la création', 'error')
      });
    }
  }

  delete(id: number) {
    if (confirm('Supprimer ce client ?')) {
      this.clientService.delete(id).subscribe({
        next: () => { this.showMessage('Client supprimé !', 'success'); this.load(); },
        error: () => this.showMessage('Erreur lors de la suppression', 'error')
      });
    }
  }

  showMessage(msg: string, type: string) {
    this.message = msg; this.messageType = type;
    setTimeout(() => this.message = '', 3000);
  }
}
