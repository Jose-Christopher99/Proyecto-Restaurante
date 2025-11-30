import { Component, inject } from '@angular/core';
import { SideBar } from "../side-bar/side-bar";
import { CommonModule } from '@angular/common';
import { Router, RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-home-administrador',
  imports: [SideBar,CommonModule,RouterOutlet],
  templateUrl: './home.html',
  styleUrl: './home.css',
})
export class HomeAdmiComponent {
  private readonly route=inject(Router);
  fechaActual: Date = new Date();

  irFacturas(){
    this.route.navigate(["home/administrador/Facturas"])
  }

  irClientes(){
    this.route.navigate(["home/administrador/Clientes"])
  }
}
