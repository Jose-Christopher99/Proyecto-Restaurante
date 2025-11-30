import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from '../services/auth-service';

export const roleGuard: (allowedRoles: string[]) => CanActivateFn =
  (allowedRoles: string[]) => {

    return () => {
      const authService = inject(AuthService);
      const router = inject(Router);
      //Obtiene el rol del empleado
      const userRole = authService.getRol();

      if (!userRole) {
        //Si no hay token o rol, se va a redirigir al login
        authService.logout();
        router.navigate(['/login']);
        return false;
      }
      //Verifica si el rol del usuario está incluido en los roles permitidos
      const isAuthorized = allowedRoles.includes(userRole);

      if (isAuthorized) {
        //Concede acceso
        return true;
      } else {
        //Si el usuario está logeado pero no tiene el rol, redirigir a una página de acceso denegado o a su propio dashboard.
        alert('Acceso Denegado. No tienes permisos para esta sección.');
        return false;
      }
    };
  };
