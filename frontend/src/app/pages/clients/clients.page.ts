import { Component, OnInit, inject, signal } from '@angular/core';
import { DatePipe, CurrencyPipe } from '@angular/common';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatDialog } from '@angular/material/dialog';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatCardModule } from '@angular/material/card';
import { MatTooltipModule } from '@angular/material/tooltip';

import { ClientFormComponent } from '../../components/client-form/client-form.component';
import { ClientTableComponent } from '../../components/client-table/client-table.component';
import { AccountListComponent } from '../../components/account-list/account-list.component';
import { TransactionFormComponent } from '../../components/transaction-form/transaction-form.component';
import { ConfirmDialogComponent } from '../../components/confirm-dialog/confirm-dialog.component';
import { CreateAccountDialogComponent } from '../../components/create-account-dialog/create-account-dialog.component';
import { ClientService } from '../../services/client.service';
import { AccountService } from '../../services/account.service';
import { Client, ClientPayload } from '../../models/client.model';
import { Account } from '../../models/account.model';
import { Transaction, TransactionPayload } from '../../models/transaction.model';

@Component({
  selector: 'app-clients-page',
  standalone: true,
  imports: [
    DatePipe,
    CurrencyPipe,
    MatButtonModule,
    MatIconModule,
    MatProgressSpinnerModule,
    MatCardModule,
    MatSnackBarModule,
    MatTooltipModule,
    ClientFormComponent,
    ClientTableComponent,
    AccountListComponent,
    TransactionFormComponent
  ],
  templateUrl: './clients.page.html',
  styleUrl: './clients.page.css'
})
export class ClientsPage implements OnInit {
  private readonly clientService = inject(ClientService);
  private readonly accountService = inject(AccountService);
  private readonly dialog = inject(MatDialog);
  private readonly snackBar = inject(MatSnackBar);

  // ── Datos ──────────────────────────────────────────────
  protected readonly clients      = signal<Client[]>([]);
  protected readonly accounts     = signal<Account[]>([]);
  protected readonly transactions = signal<Transaction[]>([]);

  // ── Estado de selección (objeto completo en memoria) ───
  protected readonly selectedClient  = signal<Client | null>(null);
  protected readonly selectedAccount = signal<Account | null>(null);

  // ── Estado de UI ───────────────────────────────────────
  protected readonly creatingClient = signal(false);
  protected readonly editingClient  = signal<Client | null>(null);

  // ── Loadings ───────────────────────────────────────────
  protected readonly loadingClients      = signal(true);
  protected readonly loadingAccounts     = signal(false);
  protected readonly loadingTransactions = signal(false);

  ngOnInit(): void {
    this.loadClients();
  }

  // ── Clientes ───────────────────────────────────────────

  protected loadClients(): void {
    this.loadingClients.set(true);
    this.clientService.getClients().subscribe({
      next: clients => {
        this.clients.set(clients);
        // Si había un cliente seleccionado, actualizar el objeto en memoria
        const current = this.selectedClient();
        if (current) {
          const updated = clients.find(c => c.id === current.id) ?? null;
          this.selectedClient.set(updated);
        }
        this.loadingClients.set(false);
      },
      error: error => {
        this.loadingClients.set(false);
        this.showError(error.message);
      }
    });
  }

  protected handleSelectClient(client: Client): void {
    this.selectedClient.set(client);
    this.selectedAccount.set(null);
    this.editingClient.set(null);
    this.creatingClient.set(false);
    this.loadAccounts(client.id);
  }

  protected goBack(): void {
    this.selectedClient.set(null);
    this.selectedAccount.set(null);
    this.editingClient.set(null);
    this.creatingClient.set(false);
    this.accounts.set([]);
    this.transactions.set([]);
  }

  protected openCreateForm(): void {
    this.creatingClient.set(true);
    this.editingClient.set(null);
    this.selectedClient.set(null);
    this.selectedAccount.set(null);
  }

  protected cancelForm(): void {
    this.creatingClient.set(false);
    this.editingClient.set(null);
  }

  protected startEdit(client: Client): void {
    this.editingClient.set(client);
    this.creatingClient.set(false);
    this.selectedClient.set(client);
  }

  protected startEditFromDetail(client: Client): void {
    this.editingClient.set(client);
    this.creatingClient.set(false);
  }

  protected handleClientSubmit(payload: ClientPayload, clientId?: number): void {
    const action = clientId
      ? this.clientService.updateClient(clientId, payload)
      : this.clientService.createClient(payload);
    action.subscribe({
      next: () => {
        this.showSuccess('Cliente guardado exitosamente');
        this.creatingClient.set(false);
        this.editingClient.set(null);
        this.loadClients();
      },
      error: error => this.showError(error.message)
    });
  }

  protected handleDelete(client: Client): void {
    const dialogRef = this.dialog.open(ConfirmDialogComponent, {
      data: {
        title: 'Eliminar cliente',
        message: `¿Seguro que deseas eliminar a ${client.firstName}?`
      }
    });
    dialogRef.afterClosed().subscribe(confirmed => {
      if (!confirmed) return;
      this.clientService.deleteClient(client.id).subscribe({
        next: () => {
          this.showSuccess('Cliente eliminado');
          if (this.selectedClient()?.id === client.id) this.goBack();
          this.loadClients();
        },
        error: error => this.showError(error.message)
      });
    });
  }

  // ── Cuentas ────────────────────────────────────────────

  protected loadAccounts(clientId: number): void {
    this.loadingAccounts.set(true);
    this.accountService.getAccountsByClient(clientId).subscribe({
      next: accounts => {
        this.accounts.set(accounts);
        const current = this.selectedAccount();
        const stillExists = current != null && accounts.some(a => a.id === current.id);
        if (stillExists) {
          this.loadTransactions(current!.id);
        } else if (accounts[0]) {
          this.selectedAccount.set(accounts[0]);
          this.loadTransactions(accounts[0].id);
        } else {
          this.selectedAccount.set(null);
          this.transactions.set([]);
        }
        this.loadingAccounts.set(false);
      },
      error: error => {
        this.loadingAccounts.set(false);
        this.showError(error.message);
      }
    });
  }

  protected handleSelectAccount(account: Account): void {
    this.selectedAccount.set(account);
    this.loadTransactions(account.id);
  }

  protected handleCreateAccount(client: Client): void {
    const dialogRef = this.dialog.open(CreateAccountDialogComponent, { width: '380px' });
    dialogRef.afterClosed().subscribe(payload => {
      if (!payload) return;
      this.accountService.createAccount(client.id, payload).subscribe({
        next: () => {
          this.showSuccess('Cuenta creada exitosamente');
          const active = this.selectedClient();
          if (active?.id === client.id) {
            this.loadAccounts(client.id);
          } else {
            this.handleSelectClient(client);
          }
        },
        error: error => this.showError(error.message)
      });
    });
  }

  // ── Transacciones ──────────────────────────────────────

  protected handleTransaction(payload: TransactionPayload): void {
    const account = this.selectedAccount();
    if (!account) return;
    this.loadingTransactions.set(true);
    this.accountService.registerTransaction(account.id, payload).subscribe({
      next: () => {
        this.showSuccess('Transacción registrada');
        this.loadAccounts(this.selectedClient()!.id);
        this.loadTransactions(account.id);
      },
      error: error => {
        this.loadingTransactions.set(false);
        this.showError(error.message);
      }
    });
  }

  private loadTransactions(accountId: number): void {
    this.loadingTransactions.set(true);
    this.accountService.getLastTransactions(accountId).subscribe({
      next: transactions => {
        this.transactions.set(transactions);
        this.loadingTransactions.set(false);
      },
      error: (error: Error) => {
        this.loadingTransactions.set(false);
        this.showError(error.message);
      }
    });
  }

  // ── Helpers ────────────────────────────────────────────

  private showError(message: string): void {
    this.snackBar.open(message, 'Cerrar', { duration: 4000, panelClass: ['snackbar-error'] });
  }

  private showSuccess(message: string): void {
    this.snackBar.open(message, 'Cerrar', { duration: 3000, panelClass: ['snackbar-success'] });
  }
}
