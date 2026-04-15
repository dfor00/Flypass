import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, catchError, throwError } from 'rxjs';

import { API_CONFIG } from '../config/api.config';
import { Account, AccountPayload } from '../models/account.model';
import { Transaction, TransactionPayload } from '../models/transaction.model';

@Injectable({ providedIn: 'root' })
export class AccountService {
  private readonly baseUrl = `${API_CONFIG.baseUrl}`;

  constructor(private readonly http: HttpClient) {}

  getAccountsByClient(clientId: number): Observable<Account[]> {
    return this.http
      .get<Account[]>(`${this.baseUrl}/clients/${clientId}/accounts`)
      .pipe(catchError(this.handleError));
  }

  createAccount(clientId: number, payload: AccountPayload): Observable<Account> {
    return this.http
      .post<Account>(`${this.baseUrl}/clients/${clientId}/accounts`, payload)
      .pipe(catchError(this.handleError));
  }

  getLastTransactions(accountId: number): Observable<Transaction[]> {
    return this.http
      .get<Transaction[]>(`${this.baseUrl}/accounts/${accountId}/last-transactions`)
      .pipe(catchError(this.handleError));
  }

  listTransactions(accountId: number): Observable<Transaction[]> {
    return this.http
      .get<Transaction[]>(`${this.baseUrl}/accounts/${accountId}/transactions`)
      .pipe(catchError(this.handleError));
  }

  registerTransaction(accountId: number, payload: TransactionPayload): Observable<Transaction> {
    return this.http
      .post<Transaction>(`${this.baseUrl}/accounts/${accountId}/transactions`, payload)
      .pipe(catchError(this.handleError));
  }

  getAccount(accountId: number): Observable<Account> {
    return this.http.get<Account>(`${this.baseUrl}/accounts/${accountId}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse) {
    const message = error.error?.message || 'Ocurrió un error inesperado';
    return throwError(() => new Error(message));
  }
}
