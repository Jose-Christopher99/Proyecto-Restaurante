import { Component, ElementRef, inject, OnInit, ViewChild } from '@angular/core';
import { SideBar } from "../side-bar/side-bar";
import { EmpleadosService } from '../../../services/empleadosService';
import { HttpClient } from '@angular/common/http';
import { Empleados } from '../../../models/empleadosClass';
import { AbstractControl, FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { PageChangedEvent, PaginationComponent } from 'ngx-bootstrap/pagination';
import Swal from 'sweetalert2';
import { CommonModule } from '@angular/common';
import { RolesService } from '../../../services/rolesService';
import { Roles } from '../../../models/rolesClass';

@Component({
  selector: 'app-empleados',
  imports: [SideBar, CommonModule, ReactiveFormsModule, PaginationComponent],
  templateUrl: './empleados.html',
  styleUrl: './empleados.css',
})
export class EmpleadosComponent implements OnInit {
  private readonly empleadosService= inject(EmpleadosService);
  private readonly rolesService= inject(RolesService);
  private readonly formBuilder = inject(FormBuilder);
  public empleados: Empleados[] = [];
  public empleadosItem: Empleados []=[];
  public roles: Roles[]=[];
  public empleadosForm!: FormGroup;
  public modalEmpleadoForm!: FormGroup;
  public editId: number | null = null;
  public submitted: boolean = false;
  public submittedEdit: boolean = false;
  public currentPage: number = 1;
  public itemsPerPage: number = 3;
  mensaje: string | null = null;
  mensajeError: string | null= null;
  @ViewChild('modalEmpleado') modalRef!: ElementRef<HTMLDivElement>;
  private bsModal: any;
  ngOnInit(): void {
    this.createFormEmpleado();
    this.listarEmpleados();
    this.getAllRoles();
  }

  getAllRoles(){
    this.rolesService.getAll().subscribe({
      next: (res) =>{
        this.roles=res;
      }
    });
  }

  listarEmpleados() {
    this.empleadosService.getAll().subscribe({
      next: (res) => {
        this.empleados = res;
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
          this.empleadosItem = this.empleados.slice(0, this.itemsPerPage);
        }
      },
      error:(err)=>{
        //Mensaje ya proveniente del interceptor
        this.mensajeError=err;
        setTimeout(()=>{
        this.mensajeError=null},7000)
      }
    });
  }

  mostrarError(text: string){
    this.mensajeError= text;
      setTimeout(()=>{
        this.mensajeError=null;
      },4000)
  }

  updateEmpleado(){
    this.submittedEdit=true;
    if(this.modalEmpleadoForm.invalid){
      this.mostrarError("¡ATENCION! Por favor ingresar los datos correctamente solicitados en los campos requeridos");
      return;
    }
    if(!this.editId) return
    const dto: Empleados ={
      idEmpleado: this.editId,
      nombre: this.fm['nombre'].value,
      apellidoP: this.fm['apellidoP'].value,
      apellidoM:this.fm['apellidoM'].value,
      idRol: this.fm['idRol'].value,
      nroDoc: this.fm['nroDoc'].value,
      tipoDoc: this.fm['tipoDoc'].value,
      telefono: this.fm['telefono'].value,
      usuario: this.fm['usuario'].value,
      contrasena: this.fm['contrasena'].value,
    }
    this.empleadosService.update(this.editId,dto).subscribe({
      next:() =>{
        this.mensaje= 'El empleado ha sido modificado exitosamente'
        this.ocultarModalEmpleado();
        this.modalEmpleadoForm.reset();
        this.editId=null;
        this.submittedEdit=false;
        this.listarEmpleados();
        setTimeout(()=>{
          this.mensaje=null;
        },2000);
      },
      error:(err)=>{
        //Mensaje ya proveniente del interceptor
        this.mensajeError=err;
        setTimeout(()=>{
        this.mensajeError=null},7000)
      }
    })
  }

  createEmpleado(){
    this.submitted=true;
    if(this.empleadosForm.invalid) {
      this.mostrarError("¡Completa todos los campos requeridos!");
      return;
    }
    const pro: Empleados ={
      nombre: this.fp['nombre'].value,
      apellidoP: this.fp['apellidoP'].value,
      apellidoM:this.fp['apellidoM'].value,
      idRol: this.fp['idRol'].value,
      nroDoc: this.fp['nroDoc'].value,
      tipoDoc: this.fp['tipoDoc'].value,
      telefono: this.fp['telefono'].value,
    }
    this.empleadosService.create(pro).subscribe({
      next:() =>{
        this.mensaje="El empleado fue registrado exitosamente";
        this.submitted=false;
        this.empleadosForm.reset();
        this.listarEmpleados();
        setTimeout(()=>{
          this.mensaje=null;
        },2000)
      },
      error:(err)=>{
        //Mensaje ya proveniente del interceptor
        this.mensajeError=err;
        setTimeout(()=>{
        this.mensajeError=null},7000)
      }
    });
  }

  deleteEmpleado(emp: Empleados) {
    const swalWithBootstrapButtons = Swal.mixin({
      customClass: {
        confirmButton: 'btn btn-success me-2',
        cancelButton: 'btn btn-danger me-2',
      },
      buttonsStyling: false,
    });
    swalWithBootstrapButtons
      .fire({
        title: '¿Desea eliminar al empleado?',
        text: 'El empleado ' + emp.nombre +' '+ emp.apellidoP+ ' será eliminado.',
        icon: 'warning',
        showCancelButton: true,
        confirmButtonText: 'Eliminar',
        cancelButtonText: 'Cancelar',
        reverseButtons: true,
      })
      .then((result) => {
        if (result.isConfirmed) {
          this.empleadosService.delete(emp.idEmpleado!).subscribe({
            next: () => {
              swalWithBootstrapButtons.fire({
                title: 'Eliminado',
                text: 'El empleado ' + emp.nombre + ' ' + emp.apellidoP + ' ha sido eliminado',
                icon: 'success',
              });
              //Al momento de guardar esa nueva categoria lista nuevamente la tabla
              this.listarEmpleados();
            },
            error: (err) => {
              //Mensaje ya proveniente del interceptor
              this.mensajeError = err;
              setTimeout(() => {
                this.mensajeError = null;
              }, 7000);
            },
          });
        } else if (result.dismiss === Swal.DismissReason.cancel) {
          swalWithBootstrapButtons.fire({
            title: 'Cancelado',
            text: 'El empleado ' + emp.nombre +' '+ emp.apellidoP+' no ha sido eliminado',
            icon: 'error',
          });
        }
      });
  }

  editarEmpleado(emp: Empleados) {
    //! -> indica que tiene valor
    this.editId = emp.idEmpleado!;
    this.modalEmpleadoForm.reset();
    //Ahora llenamos los dato
    this.modalEmpleadoForm.patchValue({
      nombre: emp.nombre,
      apellidoP: emp.apellidoP,
      apellidoM: emp.apellidoM,
      idRol: emp.idRol,
      nroDoc: emp.nroDoc,
      tipoDoc: emp.tipoDoc,
      telefono: emp.telefono,
      usuario: emp.usuario,
    });
    this.submittedEdit= false;
    this.abrirModalEmpleado();
  }

  cancelarEdicionEmpleado(){
    this.editId=null;
    this.modalEmpleadoForm.reset();
    this.submittedEdit=false;
  }

  //Creamos un metodo que nos permita crear el formulario de Productos
  createFormEmpleado(){
    const formEmp={
      nombre: ['',[
        Validators.required,Validators.pattern('^[a-zA-Z ]+$'),Validators.minLength(2), Validators.maxLength(50),
      ]],
      apellidoP:['',[
        Validators.required,Validators.pattern('^[a-zA-Z ]+$'),Validators.minLength(2), Validators.maxLength(25),
      ]],
      apellidoM:['',[
        Validators.required,Validators.pattern('^[a-zA-Z ]+$'),Validators.minLength(2), Validators.maxLength(25),
      ]],
      telefono: ['',[
        Validators.required,Validators.pattern('^(0|[1-9][0-9]*)$'),Validators.minLength(9),Validators.maxLength(9),
      ]],
      nroDoc: ['',[
        Validators.required,Validators.pattern('^(0|[1-9][0-9]*)$'),Validators.minLength(8),Validators.maxLength(12),
      ]],
      tipoDoc:['',[
        Validators.required,
      ]],
      idRol:['',[
        Validators.required,
      ]],
    };
   const formModal = {
      nombre: ['',[
        Validators.required,Validators.pattern('^[a-zA-Z ]+$'),Validators.minLength(2), Validators.maxLength(50),
      ]],
      apellidoP:['',[
        Validators.required,Validators.pattern('^[a-zA-Z ]+$'),Validators.minLength(2), Validators.maxLength(25),
      ]],
      apellidoM:['',[
        Validators.required,Validators.pattern('^[a-zA-Z ]+$'),Validators.minLength(2), Validators.maxLength(25),
      ]],
      telefono: ['',[
        Validators.required,Validators.pattern('^(0|[1-9][0-9]*)$'),Validators.minLength(9),Validators.maxLength(9),
      ]],
      nroDoc: ['',[
        Validators.required,Validators.pattern('^(0|[1-9][0-9]*)$'),Validators.minLength(8),Validators.maxLength(12),
      ]],
      tipoDoc:['',[
        Validators.required,
      ]],
      idRol:['',[
        Validators.required,
      ]],
      usuario: ['',[
        Validators.minLength(5), Validators.maxLength(10),
      ]],
      contrasena: ['',[
        Validators.minLength(6), Validators.maxLength(25),
      ]],
   }
    this.empleadosForm=this.formBuilder.group(formEmp);
    this.modalEmpleadoForm=this.formBuilder.group(formModal);
  }

  //Agregamos una funcion Genérica que nos permite simplificar el nombre de los controles
  get fp(): { [key: string]: AbstractControl } {
    return this.empleadosForm.controls;
  }

  get fm(): { [key: string]: AbstractControl } {
    return this.modalEmpleadoForm.controls;
  }

  //Creamos un metodo para abrir el modal
  private abrirModalEmpleado() {
    const m = this.modalRef.nativeElement;
    //@ts-ignore
    this.bsModal = new bootstrap.Modal(m);
    this.bsModal.show();
  }
  //Creamos un metodo para cerrar el modal
  private ocultarModalEmpleado() {
    if ((this, this.bsModal)) {
      this.bsModal.hide();
    }
  }

   pageChanged(event: PageChangedEvent): void {
    this.currentPage=event.page;
    const startItem = (event.page - 1) * event.itemsPerPage;
    const endItem = event.page * event.itemsPerPage;
    this.empleadosItem= this.empleados.slice(startItem, endItem);
  }
}
