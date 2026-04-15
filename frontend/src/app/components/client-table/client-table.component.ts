import { Component, EventEmitter, Input, Output } from '@angular/core';
import { NgIf } from '@angular/common';
import { MatTableModule } from '@angular/material/table';
import { MatMenuModule } from '@angular/material/menu';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatTooltipModule } from '@angular/material/tooltip';

import { Client } from '../../models/client.model';

@Component({
  selector: 'app-client-table',
  standalone: true,
  imports: [NgIf, MatTableModule, MatMenuModule, MatIconModule, MatButtonModule, MatTooltipModule],
  templateUrl: './client-table.component.html',
  styleUrl: './client-table.component.css'
})
export class ClientTableComponent {
  @Input({ required: true }) clients: Client[] = [];
  @Output() readonly edit = new EventEmitter<Client>();
  @Output() readonly remove = new EventEmitter<Client>();
  @Output() readonly detail = new EventEmitter<Client>();
  @Output() readonly createAccount = new EventEmitter<Client>();

  readonly displayedColumns = ['name', 'email', 'identification', 'actions'];

  protected fullName(client: Client): string {
    return `${client.firstName} ${client.lastName}`;
  }
}
