import {RouterModule, Routes} from '@angular/router';
import {AppComponent} from './app.component';
import {NgModule} from '@angular/core';
import {HeaderComponent} from './componants/header/header.component';
import {BrowserModule} from '@angular/platform-browser';
import {FooterComponent} from './componants/footer/footer.component';
import {APP_BASE_HREF} from '@angular/common';
import {HTTP_INTERCEPTORS, HttpClientModule} from '@angular/common/http';
import {NgbPaginationModule} from '@ng-bootstrap/ng-bootstrap';
import { LoginComponent } from './componants/login/login.component';
import { SignupComponent } from './componants/signup/signup.component';
import {AuthInterceptor} from '../service/interceptor/auth.interceptor';
import {AuthGuard} from '../service/activetor/auth.guard';
import {LoginSignupGuard} from '../service/activetor/login-signup.guard';
import {FormsModule} from '@angular/forms';
import {BrowserAnimationsModule} from '@angular/platform-browser/animations';
import { HomeComponent } from './componants/home/home.component';
import { BankAccountComponent } from './componants/bank-account/bank-account.component';


// http://localhost:4200/
export const routes: Routes = [

  // http://localhost:4200/active
  {path: 'home', component: HomeComponent , canActivate: [AuthGuard]},
  {path: 'login', component:  LoginComponent , canActivate: [LoginSignupGuard]},
  {path: 'sign-up', component: SignupComponent , canActivate: [LoginSignupGuard]},
  // http://localhost:4200/
  {path: '', redirectTo: '/home', pathMatch: 'full' },

  // if user enter thing without all routes
  {path: '**', redirectTo: '/home', pathMatch: 'full'  }

];

/*
*   // http://localhost:4200/
  {path: '', component:OrderItemsComponent}
* */
@NgModule({
  declarations: [
    AppComponent,
    HeaderComponent,
    FooterComponent,
    LoginComponent,
    SignupComponent,
    HomeComponent,
    BankAccountComponent

  ],
  imports: [
    BrowserModule,
    RouterModule.forRoot(routes),
    HttpClientModule,
    NgbPaginationModule,
    FormsModule,
    BrowserAnimationsModule
  ],
  providers: [{ provide: APP_BASE_HREF, useValue: '/' },
    {provide: HTTP_INTERCEPTORS, useClass: AuthInterceptor , multi: true},
  ],
  bootstrap: [
    AppComponent
  ]
})
export class AppModule { }
