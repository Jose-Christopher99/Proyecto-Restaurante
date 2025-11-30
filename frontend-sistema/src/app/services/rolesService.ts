import { inject, Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Roles } from '../models/rolesClass';

@Injectable({
  providedIn: 'root',
})
export class RolesService{
  private readonly url= environment.api;
  private readonly createUrl=`${this.url}/create/role`;
  private readonly updateUrl=`${this.url}/update/role`;
  private readonly deleteUrl=`${this.url}/delete/role`;
  private readonly readUrl=`${this.url}/read/role`;
  private readonly listUrl=`${this.url}/list/role`;
  private readonly http= inject(HttpClient);

  getAll():Observable<Roles[]>{
    return this.http.get<Roles[]>(this.listUrl);
  }

  getById(id:number):Observable<Roles>{
    return this.http.get<Roles>(`${this.readUrl}/${id}`);
  }

  create(rol:Roles):Observable<Roles>{
    return this.http.post<Roles>(this.createUrl, rol);
  }

  update(id: number, rol:Roles):Observable<Roles>{
    return this.http.put<Roles>(`${this.updateUrl}/${id}`, rol)
  }

  delete(id?:number):Observable<void>{
    return this.http.delete<void>(`${this.deleteUrl}/${id}`);
  }
}
