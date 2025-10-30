import { Component,AfterViewInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import * as L from 'leaflet';
import { Subscription } from 'rxjs';
import { HttpClientModule } from '@angular/common/http';
import { Router } from '@angular/router';



@Component({
  selector: 'app-france-map',
  standalone: true,
  imports: [CommonModule,HttpClientModule,],
  templateUrl: './france-map.html',
  styleUrl: './france-map.scss'
  
})
export class FranceMap   {

  
  constructor(private http: HttpClient, private router: Router) {}

  }