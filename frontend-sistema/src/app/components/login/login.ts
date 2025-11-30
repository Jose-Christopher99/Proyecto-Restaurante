import { Component, inject, OnInit } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth-service';
import { AbstractControl, FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';

@Component({
  selector: 'app-login',
  imports: [ReactiveFormsModule],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class LoginComponent implements OnInit {
  private readonly authService= inject(AuthService);
  private readonly route= inject(Router);
  private readonly formBuilder = inject(FormBuilder);
  public loginForm!: FormGroup;
  mensajeError: string | null = null;
  ngOnInit(): void {
    this.createFormLogin();
  }

  //En este metodo se crea el formulario
  createFormLogin() {
    const formControls = {
      usuario: [
        '',
        [
          Validators.required,
        ],
      ],
      contrasena: [
        '',
        [
          Validators.required,
        ],
      ],
    };
    this.loginForm = this.formBuilder.group(formControls);
  }

  //Agregamos una funcion Genérica que nos permite simplificar el nombre de los controles
  get fl(): { [key: string]: AbstractControl } {
    return this.loginForm.controls;
  }

  onLogin(): void {
    this.mensajeError = '';

    // 💡 Verificamos que el formulario sea válido antes de enviar
    if (this.loginForm.invalid) {
      // Opcional: Marcar todos los campos como tocados para mostrar errores de validación
      this.loginForm.markAllAsTouched();
      return;
    }

    // Usamos el valor del FormGroup para enviarlo al servicio
    const credentials = this.loginForm.value;

    this.authService.login(credentials).subscribe({
      next: () => {
        // 1. Obtener el rol después del login exitoso
        const role = this.authService.getRol();

        // 2. Redirección basada en el rol
        if (role) {
          switch (role) {
            case 'ADMINISTRADOR':
              this.route.navigate(['/home/administrador']);
              break;
            case 'MESERO':
              this.route.navigate(['/home/mesero']);
              break;
            case 'COCINERO':
              this.route.navigate(['/home/cocinero']);
              break;
            default:
              this.mensajeError = 'Rol de usuario no reconocido. Contacte al administrador.';
              this.authService.logout();
              this.route.navigate(['/login']);
              break;
          }
        } else {
          this.mensajeError = 'Token inválido o rol no encontrado. Intente nuevamente.';
          this.authService.logout();
        }
      },
      error: (err) => {
        console.error('Error de login:', err);
        // El error 401 del backend debe ser capturado aquí
        this.mensajeError = 'Usuario o contraseña incorrectos. Por favor, verifique sus credenciales.';
      }
    });
  }
  //Helper para mostrar errores de validación en la plantilla
  hasError(controlName: string, errorType: string) {
    const control = this.loginForm.get(controlName);
    return control && control.hasError(errorType) && control.touched;
  }

}
