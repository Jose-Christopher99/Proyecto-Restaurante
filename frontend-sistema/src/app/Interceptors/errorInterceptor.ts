import { HttpInterceptorFn } from '@angular/common/http';
import { catchError, throwError } from 'rxjs';

export const errorInterceptor: HttpInterceptorFn = (req, next) => {
  return next(req).pipe(
    catchError((error) => {
      let mensaje = 'Error desconocido';

      if (error?.error?.data?.cause) {
        mensaje = error.error.data.cause;
      } else if (error?.error?.message) {
        mensaje = error.error.message;
      }
      //devolvemos solo el mensaje proveniente de las excepciones dadas
      return throwError(() => mensaje);
    })
  );
};
