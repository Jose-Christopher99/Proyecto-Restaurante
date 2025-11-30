import { MetodoPagoService } from './../../../services/metodoPagoService';
import { Component, ElementRef, inject, OnInit, ViewChild } from '@angular/core';
import { SideBar } from '../side-bar/side-bar';
import { AbstractControl, FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { MetodosPago } from '../../../models/metodosPagoClass';
import { PageChangedEvent, PaginationComponent } from 'ngx-bootstrap/pagination';
import Swal from 'sweetalert2';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-metodo-pago',
  imports: [SideBar,CommonModule, ReactiveFormsModule, PaginationComponent],
  templateUrl: './metodo-pago.html',
  styleUrl: './metodo-pago.css',
})
export class MetodoPagoComponent implements OnInit {
  private readonly metodoPagoService = inject(MetodoPagoService);
  private readonly formBuilder = inject(FormBuilder);
  public metodoForm!: FormGroup;
  public modalMetodoForm!: FormGroup;
  public editId: number | null = null;
  public metodo: MetodosPago[] = [];
  public metodoItem: MetodosPago[] = [];
  public submitted: boolean = false;
  public submittedEdit: boolean = false;
  public currentPage: number = 1;
  public itemsPerPage: number = 3;
  mensaje: string | null = null;
  mensajeError: string | null = null;
  @ViewChild('modalMetodo') modalRef!: ElementRef<HTMLDivElement>;
  private bsModal: any;
  ngOnInit(): void {
    this.createFormMetodo();
    this.listarMetodos();
  }

  editarMetodo(met: MetodosPago) {
    //! -> indica que tiene valor
    this.editId = met.idMetodo!;
    this.modalMetodoForm.reset();
    //Ahora llenamos los dato
    this.modalMetodoForm.patchValue({
      tipoPago: met.tipoPago,
    });
    this.submittedEdit = false;
    this.abrirModalMetodo();
  }

  cancelarEdicionMetodo() {
    this.editId = null;
    this.modalMetodoForm.reset();
    this.submittedEdit = false;
  }

  mostrarError(text: string) {
    this.mensajeError = text;
    setTimeout(() => {
      this.mensajeError = null;
    }, 4000);
  }

  listarMetodos() {
    this.metodoPagoService.getAll().subscribe({
      next: (res) => {
        this.metodo = res;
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
          this.metodoItem = this.metodo.slice(0, this.itemsPerPage);
        }
      },
      error: (err) => {
        this.mensajeError = err;
        setTimeout(() => {
          this.mensajeError = null;
        }, 7000);
      },
    });
  }

  updateMetodo() {
    this.submittedEdit = true;
    if (this.modalMetodoForm.invalid) {
      this.mostrarError("¡ATENCION! Por favor ingresar los datos correctamente solicitados en los campos requeridos");
      return;
    }
    if (!this.editId) return;
    const dto: MetodosPago = {
      idMetodo: this.editId,
      tipoPago: this.modalMetodoForm.controls['tipoPago'].value,
    };
    this.metodoPagoService.update(this.editId, dto).subscribe({
      next: () => {
        this.mensaje = 'El método ha sido modificado exitosamente';
        this.ocultarModalMetodo();
        this.modalMetodoForm.reset();
        this.editId = null;
        this.submittedEdit = false;
        this.listarMetodos();
        setTimeout(() => {
          this.mensaje = null;
        }, 2000);
      },
    });
  }

  createMetodo() {
    this.submitted = true;
    if (this.metodoForm.invalid){
      this.mostrarError("¡Error al crear el Método de pago! Ingrese los datos solicitados");
      return;
    }
    const dto: MetodosPago = {
      tipoPago: this.metodoForm.controls['tipoPago'].value,
    };
    this.metodoPagoService.create(dto).subscribe({
      next: () => {
        this.mensaje = 'El método de pago fue añadido exitosamente';
        this.metodoForm.reset();
        this.submitted = false;
        this.listarMetodos();
        setTimeout(() => {
          this.mensaje = null;
        }, 2000);
      },
    });
  }

  delete(metodo: MetodosPago) {
    const swalWithBootstrapButtons = Swal.mixin({
      customClass: {
        confirmButton: 'btn btn-success me-2',
        cancelButton: 'btn btn-danger me-2',
      },
      buttonsStyling: false,
    });
    swalWithBootstrapButtons
      .fire({
        title: '¿Desea eliminar el Metodo de pago?',
        text: 'El método ' + metodo.tipoPago + ' sera eliminado.',
        icon: 'warning',
        showCancelButton: true,
        confirmButtonText: 'Eliminar',
        cancelButtonText: 'Cancelar',
        reverseButtons: true,
      })
      .then((result) => {
        if (result.isConfirmed) {
          this.metodoPagoService.delete(metodo.idMetodo).subscribe({
            next: (rest) => {
              console.log(rest);
              swalWithBootstrapButtons.fire({
                title: 'Eliminado',
                text: 'El método de pago ' + metodo.tipoPago + ' ha sido eliminado',
                icon: 'success',
              });
              //Al momento de guardar esa nueva categoria lista nuevamente la tabla
              this.listarMetodos();
            },
            error(err) {
              console.error(err);
            },
          });
        } else if (result.dismiss === Swal.DismissReason.cancel) {
          swalWithBootstrapButtons.fire({
            title: 'Cancelado',
            text: 'El método no ha sido eliminado',
            icon: 'error',
          });
        }
      });
  }

  //En este metodo se crea el formulario
  createFormMetodo() {
    const formControls = {
      tipoPago: [
        '',
        [
          Validators.minLength(4),
          Validators.maxLength(10),
          Validators.required,
          Validators.pattern('^[a-zA-Z ]+$'),
        ],
      ],
    };
    this.metodoForm = this.formBuilder.group(formControls);
    this.modalMetodoForm = this.formBuilder.group(formControls);
  }

  //Agregamos una funcion Genérica que nos permite simplificar el nombre de los controles
  get fc(): { [key: string]: AbstractControl } {
    return this.metodoForm.controls;
  }

  get fm(): { [key: string]: AbstractControl } {
    return this.modalMetodoForm.controls;
  }

  //Creamos un metodo para abrir el modal
  private abrirModalMetodo() {
    const m = this.modalRef.nativeElement;
    //@ts-ignore
    this.bsModal = new bootstrap.Modal(m);
    this.bsModal.show();
  }

  private ocultarModalMetodo() {
    if ((this, this.bsModal)) {
      this.bsModal.hide();
    }
  }

  pageChanged(event: PageChangedEvent): void {
    this.currentPage = event.page;
    const startItem = (event.page - 1) * event.itemsPerPage;
    const endItem = event.page * event.itemsPerPage;
    this.metodoItem = this.metodo.slice(startItem, endItem);
  }
}
