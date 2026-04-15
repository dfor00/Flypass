import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, catchError, throwError } from 'rxjs';

import { API_CONFIG } from '../config/api.config';
import { Client, ClientPayload } from '../models/client.model';

@Injectable({ providedIn: 'root' })
export class ClientService {
  private readonly baseUrl = `${API_CONFIG.baseUrl}/clients`;

  constructor(private readonly http: HttpClient) {}

  getClients(): Observable<Client[]> {
    return this.http.get<Client[]>(this.baseUrl).pipe(catchError(this.handleError));
  }

  getClient(id: number): Observable<Client> {
    return this.http.get<Client>(`${this.baseUrl}/${id}`).pipe(catchError(this.handleError));
  }

  createClient(payload: ClientPayload): Observable<Client> {
    return this.http.post<Client>(this.baseUrl, payload).pipe(catchError(this.handleError));
  }

  updateClient(id: number, payload: ClientPayload): Observable<Client> {
    return this.http.put<Client>(`${this.baseUrl}/${id}`, payload).pipe(catchError(this.handleError));
  }

  deleteClient(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse) {
    const message = error.error?.message || 'Ocurrió un error inesperado';
    return throwError(() => new Error(message));
  }
}
