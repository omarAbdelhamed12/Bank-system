// src/app/components/header/header.component.ts
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { UserService } from '../../../service/security/user.service';
import {BankAccount, BankAccountService} from '../../../service/bank-account.service';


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
      this.loadBankAccount();
    }
  }

  loadBankAccount(): void {
    this.bankAccountService.getBankAccount().subscribe({
      next: (data) => this.bankAccount = data,
      error: (err) => this.errorMessage = err.error?.message || 'Error loading account'
    });
  }

  // tslint:disable-next-line:typedef
  search(key: string) {
    const idCategoryExist = this.activatedRoute.firstChild.snapshot.paramMap.has('id');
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
