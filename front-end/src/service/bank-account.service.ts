import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface BankAccount {
  userName: string;
  accountNumber: string;
  balance: number;
}

@Injectable({
  providedIn: 'root'
})
export class BankAccountService {

  private apiUrl = 'http://localhost:7070/BankAccount/getAccount';

  constructor(private http: HttpClient) { }

  getBankAccount(): Observable<BankAccount> {
    const token = localStorage.getItem('token'); // افترض إن التوكن مخزن
    const headers = new HttpHeaders({
      Authorization: `Bearer ${token}`
    });

    return this.http.get<BankAccount>(this.apiUrl, { headers });
  }
}
