import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Beneficiary, CreateBeneficiaryRequest } from '../models/beneficiary.model';

@Injectable({
  providedIn: 'root'
})
export class BeneficiaryService {
  private readonly baseUrl = `${environment.gatewayUrl}/beneficiary-service`;

  constructor(private http: HttpClient) {}

  getAll(): Observable<Beneficiary[]> {
    return this.http.get<Beneficiary[]>(`${this.baseUrl}/queries/beneficiaries`);
  }

  getById(id: string): Observable<Beneficiary> {
    return this.http.get<Beneficiary>(`${this.baseUrl}/queries/beneficiaries/${id}`);
  }

  create(payload: CreateBeneficiaryRequest): Observable<any> {
    return this.http.post(`${this.baseUrl}/commands/beneficiaries`, payload);
  }
}
