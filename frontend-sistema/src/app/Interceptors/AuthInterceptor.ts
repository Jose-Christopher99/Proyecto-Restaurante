import { HttpInterceptorFn } from '@angular/common/http';

export const AuthInterceptor: HttpInterceptorFn = (req, next) => {
  const HABILITAR_SEGURIDAD = true;
  if (HABILITAR_SEGURIDAD) {
    // Obtener el token
    const token = localStorage.getItem('jwt_token');
    //Si el token existe, clonar la petición y añadir el encabezado
    if (token) {
      const cloned = req.clone({
        setHeaders: {
          Authorization: `Bearer ${token}`,
        },
      });
      return next(cloned);
    }
  }

  //Si no hay token, pasar la petición original
  return next(req);
};
