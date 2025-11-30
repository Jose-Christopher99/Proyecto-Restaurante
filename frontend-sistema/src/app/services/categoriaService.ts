import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Categoria } from '../models/categoriaClass';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root',
})
//Esta clase Service en Angular se encargara de hacer todas las peticiones HTTP a mi backend
//relacionadas con la entidad Categoria
export class CategoriaService {
  //READONLY => Significa que una vez instanciada la clase ese campo no va a poder modificarse. Solo se usa, no cambia.
  //Vamos a definir la ruta de este servicio
  private readonly url = environment.api;
  private readonly listarUrl= `${this.url}/list/category`;
  private readonly crearUrl= `${this.url}/create/category`;
  private readonly eliminarUrl=`${this.url}/delete/category`;
  private readonly modificarUrl=`${this.url}/update/category`;
  private readonly mostrarUrl=`${this.url}/read/category`;

  //Inyectamos el HttpClient para la comunicacion con mis APIS en el lado del Backend
  //Ademas significa que es un campo privado y solo de lectura
  private readonly http= inject(HttpClient);

  //Ahora definimos nuestro primer metodo para obtener todas las categorias creadas
  getAll():Observable<Categoria[]>{
    return this.http.get<Categoria[]>(this.listarUrl);
  }

  //Esta funcion me devolvera una categoria en base a su id
  getById(id:number):Observable<Categoria>{
    return this.http.get<Categoria>(`${this.mostrarUrl}/${id}`);
  }

  //Metodo para crear una categoria nueva que envia un objeto de tipo Categoria
  create(categoria:Categoria):Observable<Categoria>{
    return this.http.post<Categoria>(this.crearUrl, categoria);
  }

  //Metodo para actualizar una categoria existente en base a su id
  update(id:number, categoria:Categoria):Observable<Categoria>{
    return this.http.put<Categoria>(`${this.modificarUrl}/${id}`, categoria);
  }

  //Metodo para eliminar una categoria en base a su id
  delete(id?:number):Observable<void>{
    return this.http.delete<void>(`${this.eliminarUrl}/${id}`)
  }
}

