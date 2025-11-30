import { Producto } from '../../../models/productoClass';
import { Component, ElementRef, inject, OnInit, ViewChild} from '@angular/core';
import { SideBar } from "../side-bar/side-bar";
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, AbstractControl, Validators, FormsModule } from '@angular/forms';
import { CategoriaService } from '../../../services/categoriaService';
import { Categoria } from '../../../models/categoriaClass';
import Swal from 'sweetalert2';
import { ProductoService } from '../../../services/productoService';
import { PageChangedEvent, PaginationComponent } from 'ngx-bootstrap/pagination';

@Component({
  selector: 'app-productos',
  imports: [SideBar, CommonModule, ReactiveFormsModule, PaginationComponent],
  templateUrl: './productos.html',
  styleUrl: './productos.css',
})
/*
-export => Hace que la clase sea visible para que otros archivos puedan importarlo
-OnInit => Es una interfaz de Angular que representa el ciclo de vida cuando el componente se inicializa
-ngOnInit() => Es un metodo declarado de OnInit, el cual es un hook de ciclo de vida. Este método es ejecutado por
               Angular una vez iniciado el componente. Normalmente, se puede utilizar para cargar datos desde el backend.
*/
export class ProductosComponent implements OnInit {
  //Inyectamos CategoriaService para poder utilizar sus métodos o propiedades definidas.
  private readonly categoriaService = inject(CategoriaService);
  private readonly productoService = inject(ProductoService);
  private readonly formBuilder = inject(FormBuilder);
  public categoriaForm!: FormGroup;
  public modalCategoriaForm!: FormGroup;
  public productoForm!: FormGroup;
  public modalProductoForm!: FormGroup;
  public editId: number | null = null;
  public categoria: Categoria[] = [];
  public categoriaItem: Categoria[] = [];
  public producto: Producto[] = [];
  public productoItem: Producto[]=[];
  public submitted: boolean = false;
  public submittedEdit: boolean=false;
  public currentPage: number=1;
  public itemsPerPage: number = 3;
  mensaje: string | null = null;
  mensajeError: string | null= null;
  //HTMLDivElement -> Especifica que el tipo de elemento al que estamos accediendo es un elemento HTML de tipo <div>.
  @ViewChild('modalCategoria') modalRef!: ElementRef<HTMLDivElement>;
  private bsModal: any;
  @ViewChild('modalProducto') modalPRef!: ElementRef<HTMLDivElement>;
  private pModal: any;
  //Aqui podemos llamar algunos metodos necesarios
  ngOnInit(): void {
    this.createForm();
    this.createFormProducto();
    this.list();
    this.listarProducto();
  }

  editarCategoria(cat: Categoria) {
    //! -> indica que tiene valor
    this.editId = cat.idCategoria!;
    this.modalCategoriaForm.reset();
    //Ahora llenamos los dato
    this.modalCategoriaForm.patchValue({
      nombre: cat.nombre,
    });
    this.submittedEdit = false;
    this.abrirModalCategoria();
  }

  cancelarEdicionCategoria(){
    this.editId= null;
    this.modalCategoriaForm.reset();
    this.submittedEdit=false;
  }

  mostrarError(text: string){
    this.mensajeError= text;
      setTimeout(()=>{
        this.mensajeError=null;
      },4000)
  }


  list() {
    this.categoriaService.getAll().subscribe({
      next: (res) => {
        this.categoria = res;
        //Revisa si es que no estamos en la pagina 1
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
          this.categoriaItem= this.categoria.slice(0,this.itemsPerPage);
        }
      },
      error:(err)=> {
        this.mensajeError=err;
          setTimeout(()=>{
        this.mensajeError=null},7000)
      },
    });
  }

  updateCategoria(){
    this.submittedEdit=true;
    if(this.modalCategoriaForm.invalid){
      return;
    }
    if(!this.editId) return

    const dto: Categoria={
      idCategoria: this.editId,
      nombre: this.modalCategoriaForm.controls['nombre'].value,
    }
    this.categoriaService.update(this.editId,dto).subscribe({
      next:() =>{
        this.mensaje= 'La categoria ha sido modificada exitosamente'
        this.ocultarModalCategoria();
        this.modalCategoriaForm.reset();
        this.editId=null;
        this.submittedEdit=false;
        this.list();
        setTimeout(()=>{
          this.mensaje=null;
        },2000);
      },
    })
  }

  createCategoria(){
    this.submitted=true;
    if(this.categoriaForm.invalid) return
    const dto: Categoria={
      nombre: this.categoriaForm.controls['nombre'].value,
    }
    this.categoriaService.create(dto).subscribe({
      next: () =>{
        this.mensaje="La categoria fue añadida exitosamente";
        this.categoriaForm.reset();
        this.submitted=false;
        this.list();
        setTimeout(()=>{
          this.mensaje=null;
        },2000);
      }
    })
  }

  delete(categoria: Categoria) {
    const swalWithBootstrapButtons = Swal.mixin({
      customClass: {
        confirmButton: 'btn btn-success me-2',
        cancelButton: 'btn btn-danger me-2',
      },
      buttonsStyling: false,
    });
    swalWithBootstrapButtons
      .fire({
        title: '¿Desea eliminar la categoria?',
        text: 'La categoria ' + categoria.nombre + ' sera eliminado.',
        icon: 'warning',
        showCancelButton: true,
        confirmButtonText: 'Eliminar',
        cancelButtonText: 'Cancelar',
        reverseButtons: true,
      })
      .then((result) => {
        if (result.isConfirmed) {
          this.categoriaService.delete(categoria.idCategoria).subscribe({
            next: (rest) => {
              console.log(rest);
              swalWithBootstrapButtons.fire({
                title: 'Eliminado',
                text: 'La categoria ' + categoria.nombre + ' ha sido eliminada',
                icon: 'success',
              });
              //Al momento de guardar esa nueva categoria lista nuevamente la tabla
              this.list();
            },
            error(err) {
              console.error(err);
            },
          });
        } else if (result.dismiss === Swal.DismissReason.cancel) {
          swalWithBootstrapButtons.fire({
            title: 'Cancelado',
            text: 'La categoria no ha sido eliminada',
            icon: 'error',
          });
        }
      });
  }

  //En este metodo se crea el formulario
  createForm() {
    const formControls = {
      nombre: [
        '',
        [
          Validators.minLength(4),
          Validators.maxLength(10),
          Validators.required,
          Validators.pattern('^[a-zA-Z]+$'),
        ],
      ],
    };
    this.categoriaForm = this.formBuilder.group(formControls);
    this.modalCategoriaForm = this.formBuilder.group(formControls);
  }

  //Agregamos una funcion Genérica que nos permite simplificar el nombre de los controles
  get fc(): { [key: string]: AbstractControl } {
    return this.categoriaForm.controls;
  }

  get fm(): { [key: string]: AbstractControl } {
    return this.modalCategoriaForm.controls;
  }

  //Creamos un metodo para abrir el modal
  private abrirModalCategoria() {
    const m = this.modalRef.nativeElement;
    //@ts-ignore
    this.bsModal = new bootstrap.Modal(m);
    this.bsModal.show();
  }

  private ocultarModalCategoria() {
    if ((this, this.bsModal)) {
      this.bsModal.hide();
    }
  }

  pageChanged(event: PageChangedEvent): void {
    this.currentPage=event.page;
    const startItem = (event.page - 1) * event.itemsPerPage;
    const endItem = event.page * event.itemsPerPage;
    this.categoriaItem= this.categoria.slice(startItem, endItem);
  }
  //------------------------------------------------------------------------------------------------------------
  //------------------------------------------------------------------------------------------------------------
  //------------------------------------------------------------------------------------------------------------
  listarProducto() {
    this.productoService.getAll().subscribe({
      next: (res) => {
        this.producto = res;
        if(this.currentPage>1){
          //Con esto reforzamos la repaginacion a la pagina que nos encontramos
          const event: PageChangedEvent = {
            //Usa pagina guardada
            page: this.currentPage,
            //Usa los items por pagina
            itemsPerPage: this.itemsPerPage
          };
          this.pageChangedP(event)
        }else{
          //Si nos encontramos en la pagina 1 los cargara por defecto
          this.productoItem= this.producto.slice(0,this.itemsPerPage);
        }
      },
      error:(err)=> {
        this.mensajeError=err;
          setTimeout(()=>{
        this.mensajeError=null},7000)
      },
    });
  }

  updateProducto(){
    this.submittedEdit=true;
    if(this.modalProductoForm.invalid){
      this.mostrarError("¡ATENCION! Por favor ingresar los datos correctamente solicitados en los campos requeridos");
      return;
    }
    if(!this.editId) return
    const dto: Producto ={
      idProducto: this.editId,
      nombre: this.fmp['nombreProducto'].value,
      stock: this.fmp['stock'].value,
      precioUni: this.fmp['precioUni'].value,
      imagen: this.fmp['imagen'].value,
      descripcion: this.fmp['descripcion'].value,
      idCategoria: this.fmp['categoriaId'].value,
    }
    this.productoService.update(this.editId,dto).subscribe({
      next:() =>{
        this.mensaje= 'El producto ha sido modificada exitosamente'
        this.ocultarModalProducto();
        this.modalProductoForm.reset();
        this.editId=null;
        this.submittedEdit=false;
        this.listarProducto();
        setTimeout(()=>{
          this.mensaje=null;
        },2000);
      },
    })
  }

  createProducto(){
    this.submitted=true;
    if(this.productoForm.invalid) {
      this.mostrarError("¡ATENCION! Por favor ingresar los datos correctamente solicitados en los campos requeridos");
      return;
    }
    const pro: Producto ={
      nombre: this.fp['nombreProducto'].value,
      stock: this.fp['stock'].value,
      imagen: this.fp['imagen'].value,
      precioUni: this.fp['precioUni'].value,
      descripcion: this.fp['descripcion'].value,
      idCategoria: this.fp['categoriaId'].value,
    }
    this.productoService.create(pro).subscribe({
      next:() =>{
        this.mensaje="El producto fue registrado exitosamente";
        this.submitted=false;
        this.productoForm.reset();
        this.listarProducto();
        setTimeout(()=>{
          this.mensaje=null;
        },2000)
      }
    });
  }

  deleteProducto(producto: Producto) {
    const swalWithBootstrapButtons = Swal.mixin({
      customClass: {
        confirmButton: 'btn btn-success me-2',
        cancelButton: 'btn btn-danger me-2',
      },
      buttonsStyling: false,
    });
    swalWithBootstrapButtons
      .fire({
        title: '¿Desea eliminar la categoria?',
        text: 'La categoria ' + producto.nombre + ' sera eliminado.',
        icon: 'warning',
        showCancelButton: true,
        confirmButtonText: 'Eliminar',
        cancelButtonText: 'Cancelar',
        reverseButtons: true,
      })
      .then((result) => {
        if (result.isConfirmed) {
          this.productoService.delete(producto.idProducto!).subscribe({
            next: () => {
              swalWithBootstrapButtons.fire({
                title: 'Eliminado',
                text: 'La categoria ' + producto.nombre + ' ha sido eliminada',
                icon: 'success',
              });
              //Al momento de guardar esa nueva categoria lista nuevamente la tabla
              this.listarProducto();
            },
            error(err) {
              console.error(err);
            },
          });
        } else if (result.dismiss === Swal.DismissReason.cancel) {
          swalWithBootstrapButtons.fire({
            title: 'Cancelado',
            text: 'La categoria no ha sido eliminada',
            icon: 'error',
          });
        }
      });
  }

  editarProducto(p: Producto) {
    //! -> indica que tiene valor
    this.editId = p.idProducto!;
    this.modalProductoForm.reset();
    //Ahora llenamos los dato
    this.modalProductoForm.patchValue({
      nombreProducto: p.nombre,
      stock: p.stock,
      precioUni: p.precioUni,
      categoriaId: p.idCategoria,
      descripcion: p.descripcion,
    });
    this.submittedEdit= false;
    this.abrirModalProducto();
  }

  cancelarEdicionProducto(){
    this.editId=null;
    this.modalProductoForm.reset();
    this.submittedEdit=false;
  }

  //Creamos un metodo que nos permita crear el formulario de Productos
  createFormProducto(){
    const formPForm={
      nombreProducto: ['',[
        Validators.required,Validators.pattern('^[a-zA-Z ]+$'),Validators.minLength(4), Validators.maxLength(50)
      ]],
      imagen:['',[
        Validators.maxLength(255),
      ]],
      stock: ['',[
        Validators.required,Validators.pattern('^(0|[1-9][0-9]*)$'),Validators.minLength(1),Validators.maxLength(2),
      ]],
      precioUni:['',[
        Validators.required,Validators.pattern('^[0-9]{1,3}(\.[0-9]{1,2})?$'),
      ]],
      categoriaId:['',[
        Validators.required
      ]],
      descripcion:['',[
        Validators.required, Validators.pattern('^[a-zA-Z0-9. ]+$'),
      ]]
    };
    this.productoForm=this.formBuilder.group(formPForm);
    this.modalProductoForm=this.formBuilder.group(formPForm);
  }

  //Agregamos una funcion Genérica que nos permite simplificar el nombre de los controles
  get fp(): { [key: string]: AbstractControl } {
    return this.productoForm.controls;
  }

  get fmp(): { [key: string]: AbstractControl } {
    return this.modalProductoForm.controls;
  }

  //Creamos un metodo para abrir el modal
  private abrirModalProducto() {
    const m = this.modalPRef.nativeElement;
    //@ts-ignore
    this.pModal = new bootstrap.Modal(m);
    this.pModal.show();
  }
  //Creamos un metodo para cerrar el modal
  private ocultarModalProducto() {
    if ((this, this.pModal)) {
      this.pModal.hide();
    }
  }

   pageChangedP(event: PageChangedEvent): void {
    this.currentPage=event.page;
    const startItem = (event.page - 1) * event.itemsPerPage;
    const endItem = event.page * event.itemsPerPage;
    this.productoItem= this.producto.slice(startItem, endItem);
  }
}
