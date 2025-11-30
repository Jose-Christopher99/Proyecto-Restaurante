import { Component, ElementRef, inject, OnInit, ViewChild } from '@angular/core';
import { SideBar } from '../side-bar/side-bar';
import { CommonModule } from '@angular/common';
import { AbstractControl, FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { PageChangedEvent, PaginationComponent } from 'ngx-bootstrap/pagination';
import { ClientesService } from '../../../services/clientesService';
import { HttpClient } from '@angular/common/http';
import { Clientes } from '../../../models/clientesClass';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-clientes',
  imports: [SideBar, CommonModule, ReactiveFormsModule, PaginationComponent],
  templateUrl: './clientes.html',
  styleUrl: './clientes.css',
})
export class ClientesComponent implements OnInit {
  private readonly clienteService= inject(ClientesService);
  private readonly formBuilder = inject(FormBuilder);
  public clientes: Clientes[] = [];
  public clientesItem: Clientes []=[];
  public clientesForm!: FormGroup;
  public modalClienteForm!: FormGroup;
  public editId: number | null = null;
  public submitted: boolean = false;
  public submittedEdit: boolean = false;
  public currentPage: number = 1;
  public itemsPerPage: number = 5;
  mensaje: string | null = null;
  mensajeError: string | null= null;
  @ViewChild('modalCliente') modalRef!: ElementRef<HTMLDivElement>;
  private bsModal: any;
  ngOnInit(): void {
    this.createFormCliente();
    this.listarClientes();
  }

  listarClientes() {
    this.clienteService.getAll().subscribe({
      next: (res) => {
        this.clientes = res;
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
          this.clientesItem = this.clientes.slice(0, this.itemsPerPage);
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

  updateCliente(){
    this.submittedEdit=true;
    if(this.modalClienteForm.invalid){
      this.mostrarError("¡ATENCION! Por favor ingresar los datos correctamente solicitados en los campos requeridos");
      return;
    }
    if(!this.editId) return
    const dto: Clientes ={
      idCliente: this.editId,
      nombre: this.fm['nombre'].value,
      apellidoP: this.fm['apellidoP'].value,
      apellidoM:this.fm['apellidoM'].value,
      nroDoc: this.fm['nroDoc'].value,
      tipoDoc: this.fm['tipoDoc'].value,
      telefono: this.fm['telefono'].value,
      direccion: this.fm['direccion'].value,
      referencia: this.fm['referencia'].value,
    }
    this.clienteService.update(this.editId,dto).subscribe({
      next:() =>{
        this.mensaje= 'El Cliente ha sido modificado exitosamente'
        this.ocultarModalCliente();
        this.modalClienteForm.reset();
        this.editId=null;
        this.submittedEdit=false;
        this.listarClientes();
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

  createCliente(){
    this.submitted=true;
    if(this.clientesForm.invalid) {
      this.mostrarError("¡Completa todos los campos requeridos!");
      return;
    }
    const pro: Clientes ={
      nombre: this.fp['nombre'].value,
      apellidoP: this.fp['apellidoP'].value,
      apellidoM:this.fp['apellidoM'].value,
      nroDoc: this.fp['nroDoc'].value,
      tipoDoc: this.fp['tipoDoc'].value,
      telefono: this.fp['telefono'].value,
      direccion: this.fp['direccion'].value,
      referencia: this.fp['referencia'].value,
    }
    this.clienteService.create(pro).subscribe({
      next:() =>{
        this.mensaje="El cliente fue registrado exitosamente";
        this.submitted=false;
        this.clientesForm.reset();
        this.listarClientes();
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

  deleteCliente(cli: Clientes) {
    const swalWithBootstrapButtons = Swal.mixin({
      customClass: {
        confirmButton: 'btn btn-success me-2',
        cancelButton: 'btn btn-danger me-2',
      },
      buttonsStyling: false,
    });
    swalWithBootstrapButtons
      .fire({
        title: '¿Desea eliminar al cliente?',
        text: 'El cliente ' + cli.nombre +' '+ cli.apellidoP+ ' será eliminado.',
        icon: 'warning',
        showCancelButton: true,
        confirmButtonText: 'Eliminar',
        cancelButtonText: 'Cancelar',
        reverseButtons: true,
      })
      .then((result) => {
        if (result.isConfirmed) {
          this.clienteService.delete(cli.idCliente!).subscribe({
            next: () => {
              swalWithBootstrapButtons.fire({
                title: 'Eliminado',
                text: 'El cliente ' + cli.nombre + ' ' + cli.apellidoP + ' ha sido eliminado',
                icon: 'success',
              });
              //Al momento de guardar esa nueva categoria lista nuevamente la tabla
              this.listarClientes();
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
            text: 'El cliente ' + cli.nombre +' '+ cli.apellidoP+' no ha sido eliminado',
            icon: 'error',
          });
        }
      });
  }

  editarCliente(cli: Clientes) {
    //! -> indica que tiene valor
    this.editId = cli.idCliente!;
    this.modalClienteForm.reset();
    //Ahora llenamos los dato
    this.modalClienteForm.patchValue({
      nombre: cli.nombre,
      apellidoP: cli.apellidoP,
      apellidoM: cli.apellidoM,
      nroDoc: cli.nroDoc,
      tipoDoc: cli.tipoDoc,
      telefono: cli.telefono,
      direccion: cli.direccion,
      referencia: cli.referencia,
    });
    this.submittedEdit= false;
    this.abrirModalCliente();
  }

  cancelarEdicionCliente(){
    this.editId=null;
    this.modalClienteForm.reset();
    this.submittedEdit=false;
  }

  //Creamos un metodo que nos permita crear el formulario de Empleados
  createFormCliente(){
    const formCli={
      nombre: ['',[
        Validators.required,Validators.pattern('^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$'),Validators.minLength(2), Validators.maxLength(50),
      ]],
      apellidoP:['',[
        Validators.required,Validators.pattern('^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$'),Validators.minLength(2), Validators.maxLength(25),
      ]],
      apellidoM:['',[
        Validators.required,Validators.pattern('^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$'),Validators.minLength(2), Validators.maxLength(25),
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
      direccion: ['',[
        Validators.minLength(12),Validators.maxLength(50),
      ]],
      referencia: ['',[
        Validators.minLength(12),Validators.maxLength(50),
      ]],
    };
    this.clientesForm=this.formBuilder.group(formCli);
    this.modalClienteForm=this.formBuilder.group(formCli);
  }

  //Agregamos una funcion Genérica que nos permite simplificar el nombre de los controles
  get fp(): { [key: string]: AbstractControl } {
    return this.clientesForm.controls;
  }

  get fm(): { [key: string]: AbstractControl } {
    return this.modalClienteForm.controls;
  }

  //Creamos un metodo para abrir el modal
  private abrirModalCliente() {
    const m = this.modalRef.nativeElement;
    //@ts-ignore
    this.bsModal = new bootstrap.Modal(m);
    this.bsModal.show();
  }
  //Creamos un metodo para cerrar el modal
  private ocultarModalCliente() {
    if ((this, this.bsModal)) {
      this.bsModal.hide();
    }
  }

   pageChanged(event: PageChangedEvent): void {
    this.currentPage=event.page;
    const startItem = (event.page - 1) * event.itemsPerPage;
    const endItem = event.page * event.itemsPerPage;
    this.clientesItem= this.clientes.slice(startItem, endItem);
  }
}
