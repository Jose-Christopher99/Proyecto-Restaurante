import { inject, Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Clientes } from '../models/clientesClass';

@Injectable({
  providedIn: 'root',
})
export class ClientesService {
  private readonly url= environment.api;
  private readonly createUrl=`${this.url}/create/customer`;
  private readonly updateUrl=`${this.url}/update/customer`;
  private readonly deleteUrl=`${this.url}/delete/customer`;
  private readonly readUrl=`${this.url}/read/customer`;
  private readonly listUrl=`${this.url}/list/customers`;
  private readonly http= inject(HttpClient);

  getAll():Observable<Clientes[]>{
    return this.http.get<Clientes[]>(this.listUrl);
  }

  getById(id:number):Observable<Clientes>{
    return this.http.get<Clientes>(`${this.readUrl}/${id}`);
  }

  create(clientes:Clientes):Observable<Clientes>{
    return this.http.post<Clientes>(this.createUrl, clientes);
  }

  update(id: number, clientes:Clientes):Observable<Clientes>{
    return this.http.put<Clientes>(`${this.updateUrl}/${id}`, clientes)
  }

  delete(id?:number):Observable<void>{
    return this.http.delete<void>(`${this.deleteUrl}/${id}`);
  }
}
