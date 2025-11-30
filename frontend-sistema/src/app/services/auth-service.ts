import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { tap } from 'rxjs/operators';
import { jwtDecode } from 'jwt-decode';
import { Router } from '@angular/router';
import { LoginRequest } from '../interfaces/login-request';
import { JwtResponse } from '../interfaces/jwt-response';

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  private readonly http= inject(HttpClient);
  private readonly route= inject(Router);
  private authUrl=`http://localhost:9090/auth/login`;
  constructor(){}

  login(credenciales: LoginRequest):Observable<JwtResponse>{
    return this.http.post<JwtResponse>(this.authUrl, credenciales).pipe(
      tap(response => {
        localStorage.setItem('jwt_token',response.token);
      })
    )
  }

  getRol(): string | null {
    const token = localStorage.getItem('jwt_token');
    if (!token) {
      return null;
    }
    try {
      //El any es porque la estructura del payload es dinámica y contiene el rol del empleado
      const decodedToken : any = jwtDecode(token);
      //el claim rol en el backend tiene el formato ROLE_ADMINISTRADOR que se definio
      //Lo limpiamos para obtener solo ADMINISTRADOR
      const fullRole: string = decodedToken.rol || '';
      //Devolvemos el rol sin el prefijo ROLE_
      return fullRole.replace('ROLE_', '');

    } catch (error) {
      console.error('Error decodificando el token:', error);
      return null;
    }
  }
//metodo para remover el token guardado en el localstoreg al momento de cerrar sesion
  logout():void{
    localStorage.removeItem('jwt_token');
  }
}
