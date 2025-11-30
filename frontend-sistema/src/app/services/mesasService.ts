import { inject, Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Mesas } from '../models/mesasClass';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class MesasService{
  private readonly url= environment.api;
  private readonly createUrl= `${this.url}/create/table`;
  private readonly updateUrl= `${this.url}/update/table`;
  private readonly deleteUrl= `${this.url}/delete/table`;
  private readonly readUrl= `${this.url}/read/table`;
  private readonly listUrl= `${this.url}/list/table`;
  private readonly http= inject(HttpClient);

   //Ahora definimos nuestro primer metodo para obtener todas las Mesas creadas
    getAll():Observable<Mesas[]>{
      return this.http.get<Mesas[]>(this.listUrl);
    }

    //Esta funcion me devolvera una Mesa en base a su id
    getById(id:number):Observable<Mesas>{
      return this.http.get<Mesas>(`${this.readUrl}/${id}`);
    }

    //Metodo para crear una categoria nueva que envia un objeto de tipo Categoria
    create(mesa:Mesas):Observable<Mesas>{
      return this.http.post<Mesas>(this.createUrl, mesa);
    }

    //Metodo para actualizar una categoria existente en base a su id
    update(id:number, mesa:Mesas):Observable<Mesas>{
      return this.http.put<Mesas>(`${this.updateUrl}/${id}`, mesa);
    }

    //Metodo para eliminar una categoria en base a su id
    delete(id?:number):Observable<void>{
      return this.http.delete<void>(`${this.deleteUrl}/${id}`)
    }
}
