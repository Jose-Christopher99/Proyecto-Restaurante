import { Component, inject} from '@angular/core';
import { Router, RouterLink } from "@angular/router";
import { AuthService } from '../../../services/auth-service';

@Component({
  selector: 'app-side-bar',
  imports: [RouterLink],
  templateUrl: './side-bar.html',
  styleUrl: './side-bar.css',
})
export class SideBar {
  private readonly router = inject(Router);
  private readonly authService = inject(AuthService);
  cerrarSesion(){
    const confirmar= window.confirm('¿Desea cerrar sesión?');
    if(confirmar){
      this.authService.logout();
      this.router.navigate(['/login'],{
        replaceUrl:true
      });
    }
  }
}
