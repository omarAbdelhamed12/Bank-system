import { Component, OnInit } from '@angular/core';
import {TransferDto} from '../../../model/transfer-dto';
import {TransferService} from '../../../service/transfer.service';
import {TransferRequest} from '../../../model/transfer-request';
import {TransferResponse} from '../../../model/transfer-response';
import {BankAccountService} from '../../../service/bank-account.service';

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css']
})

export class HomeComponent implements OnInit {

  recipientAccountNumber = '';
  amount = 0;
  message = '';
  transfers: TransferDto[] = [];

  constructor(private transferService: TransferService , private bankAccountService: BankAccountService) { }

  ngOnInit(): void {
    this.loadTransfers();
  }

  transferFunds(): void {
    const request: TransferRequest = {
      recipientAccountNumber: this.recipientAccountNumber,
      amount: this.amount
    };

    // @ts-ignore
    // داخل دالة transferFunds بعد تحويل الأموال
    this.transferService.transferFunds(request).subscribe({
      next: (res: TransferResponse) => {
        this.message = res.message;
        this.loadTransfers(); // تحديث جدول التحويلات

        // 🔹 تحديث الحساب في الـ header
        this.bankAccountService.refreshBankAccount();
      },
      error: (err) => {
        this.message = err.error?.bundleMessage?.message_en || 'Error occurred';
      }
    });
  }

  loadTransfers(): void {
    this.transferService.getAllTransfers().subscribe({
      next: (res: TransferDto[]) => {
        this.transfers = res;
      },
      error: (err) => {
        console.error(err);
      }
    });
  }
}
