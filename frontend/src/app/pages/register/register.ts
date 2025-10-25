import { Component } from '@angular/core';
import { RouterModule } from '@angular/router';
import { Router } from '@angular/router';

@Component({
  selector: 'app-register',
  imports: [RouterModule],
  templateUrl: './register.html',
  styleUrl: './register.scss'
})
export class Register {

  constructor(private router: Router) {}

  goToLogin() {
    this.router.navigate(['/login']);
  }
}


