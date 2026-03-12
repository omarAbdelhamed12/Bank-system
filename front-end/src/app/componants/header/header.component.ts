// src/app/components/header/header.component.ts
import { Component, OnInit } from '@angular/core';
import { Router, ActivatedRoute } from '@angular/router';
import { UserService } from '../../../service/security/user.service';
import { BankAccount, BankAccountService } from '../../../service/bank-account.service';

@Component({
  selector: 'app-header',
  templateUrl: './header.component.html',
  styleUrls: ['./header.component.css']
})
export class HeaderComponent implements OnInit {

  bankAccount: BankAccount | null = null;
  errorMessage = '';

  constructor(
    private router: Router,
    private activatedRoute: ActivatedRoute,
    private userService: UserService,
    private bankAccountService: BankAccountService
  ) {}

  ngOnInit(): void {
    if (this.isUserLogin()) {
      // 🔹 اشترك في الـ Subject ليتم التحديث تلقائياً
      this.bankAccountService.bankAccount$.subscribe({
        next: account => this.bankAccount = account,
        error: err => this.errorMessage = err.error?.message || 'Error loading account'
      });

      // 🔹 أول مرة نجلب البيانات
      this.bankAccountService.getBankAccount().subscribe();
    }
  }

  isUserLogin(): boolean {
    return this.userService.isUserLogin();
  }

  isUserAdmin(): boolean {
    return this.userService.isUserAdmin();
  }

  logout(): void {
    this.userService.logout();
    this.router.navigateByUrl(`/login`);
  }
}
