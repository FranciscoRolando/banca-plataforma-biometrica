import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

export interface LoginResponse {
  token: string;
  username: string;
  expiresIn: number;
}

export interface ValidationResponse {
  recordId: number;
  sampleId: string;
  status: string;
  similarityScore: number;
  ocrText: string;
}

@Injectable({ providedIn: 'root' })
export class ApiService {

  private apiUrl = environment.apiUrl;
  private token: string | null = null;

  constructor(private http: HttpClient) {}

  login(username: string, password: string): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(`${this.apiUrl}/v1/auth/login`, { username, password });
  }

  guardarToken(token: string): void {
    this.token = token;
  }

  validarMuestra(sampleId: string, image: string, documentType: string): Observable<ValidationResponse> {
    const headers = new HttpHeaders({ Authorization: `Bearer ${this.token}` });
    return this.http.post<ValidationResponse>(
      `${this.apiUrl}/v1/biometric/validate`,
      { sampleId, image, documentType },
      { headers }
    );
  }
}