import { Component, EventEmitter, Input, Output } from '@angular/core';
import { NgIf, NgFor, CurrencyPipe } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatListModule } from '@angular/material/list';
import { MatButtonModule } from '@angular/material/button';

import { Account } from '../../models/account.model';

@Component({
  selector: 'app-account-list',
  standalone: true,
  imports: [NgIf, NgFor, CurrencyPipe, MatCardModule, MatListModule, MatButtonModule],
  templateUrl: './account-list.component.html',
  styleUrl: './account-list.component.css'
})
export class AccountListComponent {
  @Input({ required: true }) accounts: Account[] = [];
  @Input() selectedAccountId: number | null = null;
  @Output() readonly selectAccount = new EventEmitter<Account>();

  protected formatType(account: Account): string {
    return account.type === 'SAVINGS' ? 'Ahorro' : 'Corriente';
  }
}
