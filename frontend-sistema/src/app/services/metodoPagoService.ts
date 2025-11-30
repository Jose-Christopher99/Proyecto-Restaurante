import { inject, Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { MetodosPago } from '../models/metodosPagoClass';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class MetodoPagoService {
   private readonly url= environment.api;
  private readonly createUrl= `${this.url}/create/payment/methods`;
  private readonly updateUrl= `${this.url}/update/payment/methods`;
  private readonly deleteUrl= `${this.url}/delete/payment/methods`;
  private readonly readUrl= `${this.url}/read/payment/methods`;
  private readonly listUrl= `${this.url}/list/payment/methods`;
  private readonly http= inject(HttpClient);

   //Ahora definimos nuestro primer metodo para obtener todas las Mesas creadas
    getAll():Observable<MetodosPago[]>{
      return this.http.get<MetodosPago[]>(this.listUrl);
    }

    //Esta funcion me devolvera una Mesa en base a su id
    getById(id:number):Observable<MetodosPago>{
      return this.http.get<MetodosPago>(`${this.readUrl}/${id}`);
    }

    //Metodo para crear una categoria nueva que envia un objeto de tipo Categoria
    create(metodo:MetodosPago):Observable<MetodosPago>{
      return this.http.post<MetodosPago>(this.createUrl, metodo);
    }

    //Metodo para actualizar una categoria existente en base a su id
    update(id:number, metodo:MetodosPago):Observable<MetodosPago>{
      return this.http.put<MetodosPago>(`${this.updateUrl}/${id}`, metodo);
    }

    //Metodo para eliminar una categoria en base a su id
    delete(id?:number):Observable<void>{
      return this.http.delete<void>(`${this.deleteUrl}/${id}`)
    }
}
