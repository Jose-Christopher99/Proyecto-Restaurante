import { inject, Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Producto } from '../models/productoClass';

@Injectable({
  providedIn: 'root',
})
export class ProductoService {
  private readonly url = environment.api;
  private readonly listarUrl = `${this.url}/list/product`;
  private readonly crearUrl = `${this.url}/create/product`;
  private readonly modificarUrl = `${this.url}/update/product`;
  private readonly eliminarUrl = `${this.url}/delete/product`;
  private readonly buscarUrl = `${this.url}/read/product`;

  private readonly http = inject(HttpClient);

  //Definimos el metodo de listar
  getAll(): Observable<Producto[]> {
    return this.http.get<Producto[]>(this.listarUrl);
  }

  //Definimos el metodo busqueda id¿
  getById(id: number):Observable<Producto>{
    return this.http.get<Producto>(`${this.buscarUrl}/${id}`)
  }

  //Definimos el metodo crear
  create(producto:Producto):Observable<Producto>{
    return this.http.post<Producto>(this.crearUrl, producto);
  }

  //Definir el metodo modificar
  update(id:number, producto:Producto):Observable<Producto>{
    return this.http.put<Producto>(`${this.modificarUrl}/${id}`, producto)
  }

  //Definir el metodo eliminar
  delete(id:number):Observable<void>{
    return this.http.delete<void>(`${this.eliminarUrl}/${id}`)
  }

}






