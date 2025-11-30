import { AbstractControl, FormBuilder, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { FacturacionService } from './../../../services/facturacionService';
import { Component, ElementRef, inject, OnInit, ViewChild } from '@angular/core';
import { SideBar } from "../side-bar/side-bar";
import { Facturacion } from '../../../models/facturacionClass';
import { PageChangedEvent, PaginationComponent } from 'ngx-bootstrap/pagination';
import { DetalleFactura } from '../../../models/detalleFacturaClass';
import Swal from 'sweetalert2';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-facturaciones',
  imports: [SideBar,CommonModule ,PaginationComponent, ReactiveFormsModule],
  templateUrl: './facturaciones.html',
  styleUrl: './facturaciones.css',
})
export class FacturacionesComponent implements OnInit {
  private readonly facturacionService = inject(FacturacionService);
  private readonly formBuilder = inject(FormBuilder);
  public modalFacturaForm!: FormGroup;
  public editId: number | null = null;
  public factura: Facturacion[] = [];
  public facturaItem: Facturacion[] = [];
  public detalleFactura: DetalleFactura[] = [];
  public submitted: boolean = false;
  public submittedEdit: boolean = false;
  public currentPage: number = 1;
  public itemsPerPage: number = 5;
  mensaje: string | null = null;
  mensajeError: string | null = null;
  @ViewChild('modalFactura') modalRef!: ElementRef<HTMLDivElement>;
  private bsModal: any;
  ngOnInit(): void {
    this.listarFacturas();
    this.createFormFactura();
  }

  listarFacturas() {
    this.facturacionService.getHistorialFactura().subscribe({
      next: (res) => {
        this.factura = res;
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
          this.facturaItem = this.factura.slice(0, this.itemsPerPage);
        }
      },
      error:(err)=> {
        this.mensajeError=err;
          setTimeout(()=>{
        this.mensajeError=null},7000)
      },
    });
  }

  mostrarError(text: string) {
    this.mensajeError = text;
    setTimeout(() => {
      this.mensajeError = null;
    }, 4000);
  }

  cancelarFacturacion(fact: Facturacion) {
      const swalWithBootstrapButtons = Swal.mixin({
        customClass: {
          confirmButton: 'btn btn-success me-2',
          cancelButton: 'btn btn-danger me-2',
        },
        buttonsStyling: false,
      });
      swalWithBootstrapButtons
        .fire({
          title: '¿Desea cancelar orden?',
          text: 'Se generara el pago de la orden ' + fact.comprobante,
          icon: 'warning',
          showCancelButton: true,
          confirmButtonText: 'Pagar',
          cancelButtonText: 'Cancelar',
          reverseButtons: true,
        })
        .then((result) => {
          if (result.isConfirmed) {
            const estado= "CANCELADO";
            this.facturacionService.updateEstadoPago(fact.idFacturacion!,estado).subscribe({
              next: () => {
                swalWithBootstrapButtons.fire({
                  title: 'Pago Exitoso',
                  text: 'El pago del comprobante N° ' + fact.comprobante + ' ha sido exitoso.',
                  icon: 'success',
                });
                //Al momento de cancelar la orden, lista nuevamente la tabla
                this.listarFacturas();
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
              title: 'Pago Cancelado',
              text: 'El pago del comprobante N° ' + fact.comprobante + ' ha sido cancelado.',
              icon: 'error',
            });
          }
        });
    }

  mostrarFactura(fact: Facturacion) {
    //! -> indica que tiene valor
    this.editId = fact.idFacturacion!;
    this.detalleFactura= fact.detallesVenta;
    this.modalFacturaForm.reset();
    //Ahora llenamos los dato
    this.modalFacturaForm.patchValue({
      nombreCliente: fact.nombreCliente,
      metodoPago: fact.metodoPago,
      comprobante: fact.comprobante,
      montoTotal: fact.montoTotal,
      estadoPago: fact.estadoPago,
    });
    this.submittedEdit= false;
    this.abrirModalFacturacion();
  }

  cancelarVistaDetalle(){
    this.editId=null;
    this.modalFacturaForm.reset();
    this.submittedEdit=false;
  }

  //Creamos un metodo que nos permita crear el formulario de Empleados
  createFormFactura(){
    const formCli={
      nombreCliente: [{value:'', disabled:true}],
      metodoPago:[{value:'', disabled:true}],
      comprobante:[{value:'', disabled:true}],
      montoTotal:[{value:'', disabled:true}],
      estadoPago:[{value:'', disabled:true}],
    }
    this.modalFacturaForm=this.formBuilder.group(formCli);
  }

  //Agregamos una funcion Genérica que nos permite simplificar el nombre de los controles
  get fm(): { [key: string]: AbstractControl } {
    return this.modalFacturaForm.controls;
  }

  //Creamos un metodo para abrir el modal
  private abrirModalFacturacion() {
    const m = this.modalRef.nativeElement;
    //@ts-ignore
    this.bsModal = new bootstrap.Modal(m);
    this.bsModal.show();
  }


  pageChanged(event: PageChangedEvent): void {
    this.currentPage = event.page;
    const startItem = (event.page - 1) * event.itemsPerPage;
    const endItem = event.page * event.itemsPerPage;
    this.facturaItem = this.factura.slice(startItem, endItem);
  }
}
