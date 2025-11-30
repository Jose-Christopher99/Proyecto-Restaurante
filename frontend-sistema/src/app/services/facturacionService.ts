import { inject, Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Facturacion } from '../models/facturacionClass';

@Injectable({
  providedIn: 'root',
})
export class FacturacionService {
  private readonly url= environment.api;
  private readonly http= inject(HttpClient);
  private readonly listarUrl= `${this.url}/list/invoices`;
  private readonly updateUrl= `${this.url}/invoice`;
  //DEFINE EL HEADER NECESARIO PARA ENVIAR EL CUERPO COMO TEXTO PLANO AL BACKEND
  private readonly textPlain= new HttpHeaders({'Content-type': 'text/plain'});

  getHistorialFactura(): Observable<Facturacion[]>{
    return this.http.get<Facturacion[]>(this.listarUrl);
  }

  updateEstadoPago(id: number, estado:string): Observable<Facturacion>{
    return this.http.patch<Facturacion>(`${this.updateUrl}/${id}/payment-status`,estado,{headers:this.textPlain});
  }
}
