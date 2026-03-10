import { Component } from '@angular/core';
import {ActivatedRoute, Router} from '@angular/router';
import {UserService} from '../../../service/security/user.service';

@Component({
  selector: 'app-header',
  templateUrl: './header.component.html',
  styleUrls: ['./header.component.css']
})
export class HeaderComponent {
constructor(private router: Router, private activatedRoute: ActivatedRoute , private userService: UserService) {
}
  // tslint:disable-next-line:typedef
  search(key) {
    const idCategoryExist = this.activatedRoute.firstChild.snapshot.paramMap.has('id');
  }
  // tslint:disable-next-line:typedef
  isUserLogin() {
  return this.userService.isUserLogin();
  }
  // tslint:disable-next-line:typedef
  isUserAdmin() {
    return this.userService.isUserAdmin();
  }
  // tslint:disable-next-line:typedef
  logout() {
  this.userService.logout();
  this.router.navigateByUrl(`/login`);
  }
}
