import { Component, ElementRef, inject, OnInit, ViewChild } from '@angular/core';
import { SideBar } from "../side-bar/side-bar";
import { RolesService } from '../../../services/rolesService';
import { AbstractControl, FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { PageChangedEvent, PaginationComponent } from 'ngx-bootstrap/pagination';
import { Roles } from '../../../models/rolesClass';
import Swal from 'sweetalert2';
import { onErrorResumeNext } from 'rxjs';

@Component({
  selector: 'app-roles',
  imports: [SideBar,CommonModule, ReactiveFormsModule, PaginationComponent],
  templateUrl: './roles.html',
  styleUrl: './roles.css',
})
export class RolesComponent implements OnInit{
  private readonly rolesService = inject(RolesService);
  private readonly formBuilder = inject(FormBuilder);
  public rolesForm!: FormGroup;
  public modalRolesForm!: FormGroup;
  public editId: number | null = null;
  public roles: Roles[] = [];
  public rolesItem: Roles[] = [];
  public submitted: boolean = false;
  public submittedEdit: boolean = false;
  public currentPage: number = 1;
  public itemsPerPage: number = 3;
  mensaje: string | null = null;
  mensajeError: string | null = null;
  @ViewChild('modalRoles') modalRef!: ElementRef<HTMLDivElement>;
  private bsModal: any;
  ngOnInit(): void {
    this.createFormRol();
    this.listarRoles();
  }

  editarRol(rol: Roles) {
    //! -> indica que tiene valor
    this.editId = rol.idRol!;
    this.modalRolesForm.reset();
    //Ahora llenamos los dato
    this.modalRolesForm.patchValue({
      nombre: rol.nombreRol,
    });
    this.submittedEdit = false;
    this.abrirModalRol();
  }

  cancelarEdicionRol() {
    this.editId = null;
    this.modalRolesForm.reset();
    this.submittedEdit = false;
  }

  mostrarError(text: string) {
    this.mensajeError = text;
    setTimeout(() => {
      this.mensajeError = null;
    }, 4000);
  }

  listarRoles() {
    this.rolesService.getAll().subscribe({
      next: (res) => {
        this.roles = res;
        //Revisa si es que no estamos en la pagina 1
        if (this.currentPage > 1) {
          //Con esto reforzamos la repaginacion a la pagina que nos encontramos
          const event: PageChangedEvent = {
            //Usa pagina guardada
            page: this.currentPage,
            //Usa los items por pagina
            itemsPerPage: this.itemsPerPage,
          };
          this.pageChanged(event);
        } else {
          //Si nos encontramos en la pagina 1 los cargara por defecto
          this.rolesItem = this.roles.slice(0, this.itemsPerPage);
        }
      },
      error:(err)=> {
        this.mensajeError=err;
          setTimeout(()=>{
        this.mensajeError=null},7000)
      },
    });
  }

  updateRoles() {
    this.submittedEdit = true;
    if (this.modalRolesForm.invalid) {
      this.mostrarError("¡ATENCION! Por favor ingresar los datos correctamente solicitados en los campos requeridos");
      return;
    }
    if (!this.editId) return;
    const dto: Roles = {
      idRol: this.editId,
      nombreRol: this.fm['nombre'].value,
    };
    this.rolesService.update(this.editId, dto).subscribe({
      next: () => {
        this.mensaje = 'El rol del empleado ha sido modificado exitosamente';
        this.ocultarModalRol();
        this.modalRolesForm.reset();
        this.editId = null;
        this.submittedEdit = false;
        this.listarRoles();
        setTimeout(() => {
          this.mensaje = null;
        }, 2000);
      },
    });
  }

  createRoles() {
    this.submitted = true;
    if (this.rolesForm.invalid){
      this.mostrarError("¡Error al crear el Rol! Por favor, ngrese los datos correctos");
      return;
    }
    const dto: Roles = {
      nombreRol: this.rolesForm.controls['nombre'].value,
    };
    this.rolesService.create(dto).subscribe({
      next: () => {
        this.mensaje = 'El Rol del empleado fue añadido exitosamente';
        this.rolesForm.reset();
        this.submitted = false;
        this.listarRoles();
        setTimeout(() => {
          this.mensaje = null;
        }, 2000);
      },
    });
  }

  delete(rol: Roles) {
    const swalWithBootstrapButtons = Swal.mixin({
      customClass: {
        confirmButton: 'btn btn-success me-2',
        cancelButton: 'btn btn-danger me-2',
      },
      buttonsStyling: false,
    });
    swalWithBootstrapButtons
      .fire({
        title: '¿Desea eliminar el Rol del empleado?',
        text: 'El rol ' + rol.nombreRol + ' sera eliminado.',
        icon: 'warning',
        showCancelButton: true,
        confirmButtonText: 'Eliminar',
        cancelButtonText: 'Cancelar',
        reverseButtons: true,
      })
      .then((result) => {
        if (result.isConfirmed) {
          this.rolesService.delete(rol.idRol).subscribe({
            next: (rest) => {
              console.log(rest);
              swalWithBootstrapButtons.fire({
                title: 'Eliminado',
                text: 'El Rol ' +rol.nombreRol+ ' ha sido eliminado',
                icon: 'success',
              });
              //Al momento de guardar esa nueva categoria lista nuevamente la tabla
              this.listarRoles();
            },
            error(err) {
              console.error(err);
            },
          });
        } else if (result.dismiss === Swal.DismissReason.cancel) {
          swalWithBootstrapButtons.fire({
            title: 'Cancelado',
            text: 'El Rol del empleado no ha sido eliminado',
            icon: 'error',
          });
        }
      });
  }

  //En este metodo se crea el formulario
  createFormRol() {
    const formControls = {
      nombre: [
        '',
        [
          Validators.minLength(4),
          Validators.maxLength(15),
          Validators.required,
          Validators.pattern('^[a-zA-Z]+$'),
        ],
      ],
    };
    this.rolesForm = this.formBuilder.group(formControls);
    this.modalRolesForm = this.formBuilder.group(formControls);
  }

  //Agregamos una funcion Genérica que nos permite simplificar el nombre de los controles
  get fc(): { [key: string]: AbstractControl } {
    return this.rolesForm.controls;
  }

  get fm(): { [key: string]: AbstractControl } {
    return this.modalRolesForm.controls;
  }

  //Creamos un metodo para abrir el modal
  private abrirModalRol() {
    const m = this.modalRef.nativeElement;
    //@ts-ignore
    this.bsModal = new bootstrap.Modal(m);
    this.bsModal.show();
  }

  private ocultarModalRol() {
    if ((this, this.bsModal)) {
      this.bsModal.hide();
    }
  }

  pageChanged(event: PageChangedEvent): void {
    this.currentPage = event.page;
    const startItem = (event.page - 1) * event.itemsPerPage;
    const endItem = event.page * event.itemsPerPage;
    this.rolesItem = this.roles.slice(startItem, endItem);
  }
}
