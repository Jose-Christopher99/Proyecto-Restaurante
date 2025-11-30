import { Component, ElementRef, inject, OnInit, ViewChild } from '@angular/core';
import { SideBar } from "../side-bar/side-bar";
import { MesasService } from '../../../services/mesasService';
import { AbstractControl, FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Mesas } from '../../../models/mesasClass';
import { PageChangedEvent, PaginationComponent } from 'ngx-bootstrap/pagination';
import Swal from 'sweetalert2';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-mesas',
  imports: [SideBar,CommonModule, ReactiveFormsModule, PaginationComponent],
  templateUrl: './mesas.html',
  styleUrl: './mesas.css',
})
export class MesasComponent implements OnInit{
  private readonly mesaServices= inject(MesasService);
  private readonly formBuilder = inject(FormBuilder);
  public mesasForm!: FormGroup;
  public modalMesasForm!: FormGroup;
  public editId: number | null = null;
  public mesa: Mesas[] = [];
  public mesaItem: Mesas[] = [];
  public submitted: boolean = false;
  public submittedEdit: boolean=false;
  public currentPage: number=1;
  public itemsPerPage: number = 3;
  mensaje: string | null = null;
  mensajeError: string | null= null;
  @ViewChild('modalMesas') modalRef!: ElementRef<HTMLDivElement>;
  private bsModal: any;
  ngOnInit(): void {
    this.createFormMesa();
    this.listarMesas();
  }

  mostrarError(text: string){
    this.mensajeError= text;
      setTimeout(()=>{
        this.mensajeError=null;
      },4000)
  }

  listarMesas() {
    this.mesaServices.getAll().subscribe({
      next: (res) => {
        this.mesa = res;
        if(this.currentPage>1){
          //Con esto reforzamos la repaginacion a la pagina que nos encontramos
          const event: PageChangedEvent = {
            //Usa pagina guardada
            page: this.currentPage,
            //Usa los items por pagina
            itemsPerPage: this.itemsPerPage
          };
          this.pageChanged(event)
        }else{
          //Si nos encontramos en la pagina 1 los cargara por defecto
          this.mesaItem= this.mesa.slice(0,this.itemsPerPage);
        }
      },
      error:(err)=> {
        this.mensajeError=err;
          setTimeout(()=>{
        this.mensajeError=null},7000)
      },
    });
  }

  updateMesa(){
    this.submittedEdit=true;
    if(this.modalMesasForm.invalid){
      this.mostrarError("¡ATENCION! Por favor ingresar los datos correctamente solicitados en los campos requeridos");
      return;
    }
    if(!this.editId) return
    const dto: Mesas ={
      idMesa: this.editId,
      numero: this.fm['nro'].value,
      disponibilidad: this.fm['disponibilidad'].value,
    }
    this.mesaServices.update(this.editId,dto).subscribe({
      next:() =>{
        this.mensaje= 'La mesa ha sido modificada exitosamente'
        this.ocultarModalMesa();
        this.modalMesasForm.reset();
        this.editId=null;
        this.submittedEdit=false;
        this.listarMesas();
        setTimeout(()=>{
          this.mensaje=null;
        },2000);
      },
    })
  }

  createMesa(){
    this.submitted=true;
    if(this.mesasForm.invalid) {
      this.mostrarError("Error al crear la mesa (solo se aceptan N° 1-99)");
      return;
    }
    const pro: Mesas ={
       numero: this.fp['nro'].value,
    }
    this.mesaServices.create(pro).subscribe({
      next:() =>{
        this.mensaje="La mesa fue registrada exitosamente";
        this.submitted=false;
        this.mesasForm.reset();
        this.listarMesas();
        setTimeout(()=>{
          this.mensaje=null;
        },2000)
      },
    });
  }

  deleteMesa(mesa: Mesas) {
    const swalWithBootstrapButtons = Swal.mixin({
      customClass: {
        confirmButton: 'btn btn-success me-2',
        cancelButton: 'btn btn-danger me-2',
      },
      buttonsStyling: false,
    });
    swalWithBootstrapButtons
      .fire({
        title: '¿Desea eliminar la Mesa?',
        text: 'La Mesa ' + mesa.numero + ' sera eliminada.',
        icon: 'warning',
        showCancelButton: true,
        confirmButtonText: 'Eliminar',
        cancelButtonText: 'Cancelar',
        reverseButtons: true,
      })
      .then((result) => {
        if (result.isConfirmed) {
          this.mesaServices.delete(mesa.idMesa!).subscribe({
            next: () => {
              swalWithBootstrapButtons.fire({
                title: 'Eliminado',
                text: 'La mesa ' + mesa.numero + ' ha sido eliminada',
                icon: 'success',
              });
              //Al momento de guardar esa nueva categoria lista nuevamente la tabla
              this.listarMesas();
            },
            error(err) {
              console.error(err);
            },
          });
        } else if (result.dismiss === Swal.DismissReason.cancel) {
          swalWithBootstrapButtons.fire({
            title: 'Cancelado',
            text: 'La mesa '+mesa.numero+' no ha sido eliminada',
            icon: 'error',
          });
        }
      });
  }

  editarMesa(m: Mesas) {
    //! -> indica que tiene valor
    this.editId = m.idMesa!;
    this.modalMesasForm.reset();
    //Ahora llenamos los dato
    this.modalMesasForm.patchValue({
      nro: m.numero,
      disponibilidad: m.disponibilidad
    });
    this.submittedEdit= false;
    this.abrirModalMesa();
  }

  cancelarEdicionMesa(){
    this.editId=null;
    this.modalMesasForm.reset();
    this.submittedEdit=false;
  }

  //Creamos un metodo que nos permita crear el formulario de Productos
  createFormMesa(){
   const nroControl = ['',
     [ Validators.required,
       Validators.pattern('^(0|[1-9][0-9]*)$'),
       Validators.minLength(1),
       Validators.maxLength(2),
     ],
   ];
   const disponibilidadControl = ['',
     [ Validators.required,
       Validators.pattern('^[a-zA-Z]+$')
     ],
   ];
   // Formulario de CREACIÓN
   this.mesasForm = this.formBuilder.group({nro: nroControl});
   // Formulario de EDICIÓN (necesita NRO y disponibilidad)
   this.modalMesasForm = this.formBuilder.group({nro: nroControl,disponibilidad: disponibilidadControl});
  }

  //Agregamos una funcion Genérica que nos permite simplificar el nombre de los controles
  get fp(): { [key: string]: AbstractControl } {
    return this.mesasForm.controls;
  }

  get fm(): { [key: string]: AbstractControl } {
    return this.modalMesasForm.controls;
  }

  //Creamos un metodo para abrir el modal
  private abrirModalMesa() {
    const m = this.modalRef.nativeElement;
    //@ts-ignore
    this.bsModal = new bootstrap.Modal(m);
    this.bsModal.show();
  }
  //Creamos un metodo para cerrar el modal
  private ocultarModalMesa() {
    if ((this, this.bsModal)) {
      this.bsModal.hide();
    }
  }

   pageChanged(event: PageChangedEvent): void {
    this.currentPage=event.page;
    const startItem = (event.page - 1) * event.itemsPerPage;
    const endItem = event.page * event.itemsPerPage;
    this.mesaItem= this.mesa.slice(startItem, endItem);
  }
}
