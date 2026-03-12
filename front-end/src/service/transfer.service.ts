import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

// واجهات الـ DTO
export interface TransferDto {
  senderAccountNumber: string;
  recipientAccountNumber: string;
  amount: number;
  transferDate: string;
}

export interface TransferRequestVm {
  recipientAccountNumber: string;
  amount: number;
}

export interface TransferResponseVm {
  senderAccount: string;
  recipientAccount: string;
  amount: number;
  message: string;
}

@Injectable({
  providedIn: 'root'
})
export class TransferService {

  private baseUrl = 'http://localhost:7070/transfers';

  constructor(private http: HttpClient) { }

  // 🔹 توليد headers مع التوكن
  // tslint:disable-next-line:typedef
  private getAuthHeaders() {
    const token = localStorage.getItem('token'); // التوكن بعد login
    return {
      headers: new HttpHeaders({
        Authorization: `Bearer ${token}`,
        'Content-Type': 'application/json'
      })
    };
  }

  // إرسال التحويل
  transferFunds(request: TransferRequestVm): Observable<TransferResponseVm> {
    return this.http.post<TransferResponseVm>(
      `${this.baseUrl}`,
      request,
      this.getAuthHeaders()
    );
  }

  // جلب كل التحويلات
  getAllTransfers(): Observable<TransferDto[]> {
    return this.http.get<TransferDto[]>(
      `${this.baseUrl}/getAllTransfer`,
      this.getAuthHeaders()
    );
  }
}
