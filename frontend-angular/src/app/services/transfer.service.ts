import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { CreateTransferRequest, Transfer, TransferStatus } from '../models/transfer.model';

@Injectable({
  providedIn: 'root'
})
export class TransferService {
  private readonly baseUrl = `${environment.gatewayUrl}/transfer-service`;

  constructor(private http: HttpClient) {}

  getAll(): Observable<Transfer[]> {
    return this.http.get<Transfer[]>(`${this.baseUrl}/queries/transfers`);
  }

  getById(id: string): Observable<Transfer> {
    return this.http.get<Transfer>(`${this.baseUrl}/queries/transfers/${id}`);
  }

  create(payload: CreateTransferRequest): Observable<any> {
    return this.http.post(`${this.baseUrl}/commands/transfers`, payload);
  }

  updateStatus(id: string, status: TransferStatus): Observable<any> {
    return this.http.put(`${this.baseUrl}/commands/transfers/${id}/status`, { status });
  }
}
