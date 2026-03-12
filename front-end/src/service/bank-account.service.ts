// src/app/service/bank-account.service.ts
import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable, BehaviorSubject } from 'rxjs';
import { tap } from 'rxjs/operators';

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

  // 🔹 Subject لمشاركة آخر بيانات الحساب
  private bankAccountSubject = new BehaviorSubject<BankAccount | null>(null);
  bankAccount$ = this.bankAccountSubject.asObservable();

  constructor(private http: HttpClient) { }

  // جلب بيانات الحساب وتحديث Subject
  getBankAccount(): Observable<BankAccount> {
    const token = localStorage.getItem('token');
    const headers = new HttpHeaders({
      Authorization: `Bearer ${token}`
    });

    return this.http.get<BankAccount>(this.apiUrl, { headers }).pipe(
      tap(account => this.bankAccountSubject.next(account)) // تحديث الـ Subject
    );
  }

  // استدعاء لتحديث الحساب بعد أي عملية تحويل
  refreshBankAccount(): void {
    this.getBankAccount().subscribe();
  }
}
