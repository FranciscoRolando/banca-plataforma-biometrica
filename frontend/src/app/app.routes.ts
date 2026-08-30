import { Routes } from '@angular/router';
import { LoginComponent } from './login/login.component';
import { BiometricValidationComponent } from './biometric-validation/biometric-validation.component';

export const routes: Routes = [
  { path: 'login', component: LoginComponent },
  { path: 'validacion', component: BiometricValidationComponent },
  { path: '', redirectTo: 'login', pathMatch: 'full' }
];