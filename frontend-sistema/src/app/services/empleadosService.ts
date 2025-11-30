import { inject, Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Empleados } from '../models/empleadosClass';

@Injectable({
  providedIn: 'root',
})
export class EmpleadosService {
  private readonly url= environment.api;
  private readonly createUrl=`${this.url}/create/employee`;
  private readonly updateUrl=`${this.url}/update/employee`;
  private readonly deleteUrl=`${this.url}/delete/employee`;
  private readonly readUrl=`${this.url}/read/employee`;
  private readonly listUrl=`${this.url}/list/employees`;
  private readonly http= inject(HttpClient);

  getAll():Observable<Empleados[]>{
    return this.http.get<Empleados[]>(this.listUrl);
  }

  getById(id:number):Observable<Empleados>{
    return this.http.get<Empleados>(`${this.readUrl}/${id}`);
  }

  create(empleados:Empleados):Observable<Empleados>{
    return this.http.post<Empleados>(this.createUrl, empleados);
  }

  update(id: number, empleados:Empleados):Observable<Empleados>{
    return this.http.put<Empleados>(`${this.updateUrl}/${id}`, empleados)
  }

  delete(id?:number):Observable<void>{
    return this.http.delete<void>(`${this.deleteUrl}/${id}`);
  }
}
