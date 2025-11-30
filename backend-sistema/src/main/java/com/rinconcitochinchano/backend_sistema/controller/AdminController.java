package com.rinconcitochinchano.backend_sistema.controller;

import com.rinconcitochinchano.backend_sistema.dto.*;
import com.rinconcitochinchano.backend_sistema.service.general.service.*;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/administrator")
@CrossOrigin(origins = "http://localhost:4200")
@PreAuthorize("hasRole('ADMINISTRADOR')")
public class AdminController {
    private CategoriaService categoriaService;
    private MesaService mesaService;
    private RolService rolService;
    private MetodoPagoService metodoPagoService;
    private ProductosService productosService;
    private ClienteService clienteService;
    private EmpleadoService empleadoService;
    private FacturacionService facturacionService;

    public AdminController(FacturacionService facturacionService,CategoriaService categoriaService, MesaService mesaService, RolService rolService, MetodoPagoService metodoPagoService, ProductosService productosService, ClienteService clienteService, EmpleadoService empleadoService) {
        this.categoriaService = categoriaService;
        this.mesaService = mesaService;
        this.rolService = rolService;
        this.metodoPagoService = metodoPagoService;
        this.productosService = productosService;
        this.clienteService = clienteService;
        this.empleadoService = empleadoService;
        this.facturacionService= facturacionService;
    }

    //METODOS CRUD PARA CATEGORIAS IMPLEMENTANDO API REST
    @PostMapping("/create/category")
    public ResponseEntity<CategoriaDTO> crear(@RequestBody CategoriaDTO categoriaDTO) throws ServiceException {
        CategoriaDTO create= categoriaService.crear(categoriaDTO);
        return new ResponseEntity<>(create, HttpStatus.CREATED);
    }

    @PutMapping("/update/category/{id}")
    public ResponseEntity<CategoriaDTO> modificar(@PathVariable Integer id, @RequestBody CategoriaDTO categoriaDTO) throws ServiceException{
        CategoriaDTO update= categoriaService.modificar(id,categoriaDTO);
        return ResponseEntity.ok(update);
    }

    @DeleteMapping("/delete/category/{id}")
    public ResponseEntity<Void> eliminarCategoria(@PathVariable Integer id)throws ServiceException{
        categoriaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/read/category/{id}")
    public ResponseEntity<CategoriaDTO> buscarCategoria(@PathVariable Integer id) throws ServiceException{
        CategoriaDTO read= categoriaService.buscar(id);
        return ResponseEntity.ok(read);
    }

    @GetMapping("/list/category")
    public ResponseEntity<List<CategoriaDTO>> listarCategorias()throws ServiceException{
        return ResponseEntity.ok(categoriaService.mostrar());
    }

    /*--------------------------------------------------------------------------------------------------------------------------------------------------------------*/
    //METODOS CRUD PARA MESAS IMPLEMENTANDO API REST
    @PostMapping("/create/table")
    public ResponseEntity<MesaDTO> crear(@RequestBody MesaDTO mesaDTO) throws ServiceException{
        MesaDTO create= mesaService.crear(mesaDTO);
        return new ResponseEntity<>(create,HttpStatus.CREATED);
    }

    @PutMapping("/update/table/{id}")
    public ResponseEntity<MesaDTO> modificar(@PathVariable Integer id, @RequestBody MesaDTO mesaDTO) throws ServiceException{
        MesaDTO update= mesaService.modificar(id,mesaDTO);
        return ResponseEntity.ok(update);
    }

    @DeleteMapping("/delete/table/{id}")
    public ResponseEntity<Void> eliminarMesa(@PathVariable Integer id) throws ServiceException{
        mesaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/read/table/{id}")
    public ResponseEntity<MesaDTO> buscarMesa(@PathVariable Integer id) throws ServiceException{
        MesaDTO dto= mesaService.buscar(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/list/table")
    public ResponseEntity<List<MesaDTO>> listarMesas() throws ServiceException{
        return ResponseEntity.ok(mesaService.mostrar());
    }

    /*--------------------------------------------------------------------------------------------------------------------------------------------------------------*/
    //METODOS CRUD PARA ROLES IMPLEMENTANDO API REST
    @PostMapping("/create/role")
    public ResponseEntity<RolesDTO> crear(@RequestBody RolesDTO rolesDTO) throws ServiceException {
        RolesDTO create= rolService.crear(rolesDTO);
        return new ResponseEntity<>(create, HttpStatus.CREATED);
    }

    @PutMapping("/update/role/{id}")
    public ResponseEntity<RolesDTO> modificar(@PathVariable Integer id, @RequestBody RolesDTO rolesDTO) throws ServiceException{
        RolesDTO update= rolService.modificar(id,rolesDTO);
        return ResponseEntity.ok(update);
    }

    @DeleteMapping("/delete/role/{id}")
    public ResponseEntity<Void> eliminarRol(@PathVariable Integer id)throws ServiceException{
        rolService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/read/role/{id}")
    public ResponseEntity<RolesDTO> buscarRol(@PathVariable Integer id) throws ServiceException{
        RolesDTO read= rolService.buscar(id);
        return ResponseEntity.ok(read);
    }

    @GetMapping("/list/role")
    public ResponseEntity<List<RolesDTO>> listarRoles()throws ServiceException{
        return ResponseEntity.ok(rolService.mostrar());
    }

    /*--------------------------------------------------------------------------------------------------------------------------------------------------------------*/
    //METODOS CRUD PARA METODOS DE PAGO IMPLEMENTANDO API REST
    @PostMapping("/create/payment/methods")
    public ResponseEntity<MetodoPagoDTO> crear(@RequestBody MetodoPagoDTO metodoPagoDTO) throws ServiceException {
        MetodoPagoDTO create= metodoPagoService.crear(metodoPagoDTO);
        return new ResponseEntity<>(create, HttpStatus.CREATED);
    }

    @PutMapping("/update/payment/methods/{id}")
    public ResponseEntity<MetodoPagoDTO> modificar(@PathVariable Integer id, @RequestBody MetodoPagoDTO metodoPagoDTO) throws ServiceException{
        MetodoPagoDTO update= metodoPagoService.modificar(id,metodoPagoDTO);
        return ResponseEntity.ok(update);
    }

    @DeleteMapping("/delete/payment/methods/{id}")
    public ResponseEntity<Void> eliminarMetodoPago(@PathVariable Integer id)throws ServiceException{
        metodoPagoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/read/payment/methods/{id}")
    public ResponseEntity<MetodoPagoDTO> buscarMetodoPago(@PathVariable Integer id) throws ServiceException{
        MetodoPagoDTO read= metodoPagoService.buscar(id);
        return ResponseEntity.ok(read);
    }

    @GetMapping("/list/payment/methods")
    public ResponseEntity<List<MetodoPagoDTO>> listarMetodoPago()throws ServiceException{
        return ResponseEntity.ok(metodoPagoService.mostrar());
    }

    /*--------------------------------------------------------------------------------------------------------------------------------------------------------------*/
    //METODOS CRUD PARA PRODUCTOS IMPLEMENTANDO API REST
    @PostMapping("/create/product")
    public ResponseEntity<ProductoDTO> crear(@RequestBody ProductoDTO dto) throws ServiceException{
        ProductoDTO crearProducto= productosService.crear(dto);
        return new ResponseEntity<>(crearProducto,HttpStatus.CREATED);
    }

    @PutMapping("/update/product/{id}")
    public ResponseEntity<ProductoDTO> modificar(@PathVariable Integer id, @RequestBody ProductoDTO productoDTO) throws ServiceException{
        ProductoDTO update= productosService.modificar(id, productoDTO);
        return ResponseEntity.ok(update);
    }

    @DeleteMapping("/delete/product/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Integer id) throws ServiceException{
        productosService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/read/product/{id}")
    public ResponseEntity<ProductoDTO> buscarProducto(@PathVariable Integer id) throws ServiceException{
        ProductoDTO dto=productosService.buscar(id);
        return  ResponseEntity.ok(dto);
    }

    @GetMapping("/list/product")
    public ResponseEntity<List<ProductoDTO>> listarProductos() throws ServiceException{
        return ResponseEntity.ok(productosService.mostrar());
    }

    /*--------------------------------------------------------------------------------------------------------------------------------------------------------------*/
    //METODOS CRUD PARA CLIENTES IMPLEMENTANDO API REST
    @PostMapping("/create/customer")
    public ResponseEntity<ClienteDTO> crear(@RequestBody ClienteDTO clienteDTO) throws ServiceException {
        ClienteDTO create= clienteService.crear(clienteDTO);
        return new ResponseEntity<>(create, HttpStatus.CREATED);
    }

    @PutMapping("/update/customer/{id}")
    public ResponseEntity<ClienteDTO> modificar(@PathVariable Integer id, @RequestBody ClienteDTO clienteDTO) throws ServiceException{
        ClienteDTO update= clienteService.modificar(id,clienteDTO);
        return ResponseEntity.ok(update);
    }

    @DeleteMapping("/delete/customer/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Integer id)throws ServiceException{
        clienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/read/customer/{id}")
    public ResponseEntity<ClienteDTO> buscarCliente(@PathVariable Integer id) throws ServiceException{
        ClienteDTO read= clienteService.buscar(id);
        return ResponseEntity.ok(read);
    }

    @GetMapping("/list/customers")
    public ResponseEntity<List<ClienteDTO>> listarClientes()throws ServiceException{
        return ResponseEntity.ok(clienteService.mostrar());
    }

    /*--------------------------------------------------------------------------------------------------------------------------------------------------------------*/
    //METODOS CRUD PARA EMPLEADOS IMPLEMENTANDO API REST
    @PostMapping("/create/employee")
    public ResponseEntity<EmpleadoDTO> crear(@RequestBody EmpleadoDTO empleadoDTO) throws ServiceException{
        EmpleadoDTO crearEmpleado= empleadoService.crear(empleadoDTO);
        return new ResponseEntity<>(crearEmpleado,HttpStatus.CREATED);
    }

    @PutMapping("/update/employee/{id}")
    public ResponseEntity<EmpleadoDTO> modificar(@PathVariable Integer id, @RequestBody EmpleadoDTO empleadoDTO) throws ServiceException{
        EmpleadoDTO update= empleadoService.modificar(id, empleadoDTO);
        return ResponseEntity.ok(update);
    }

    @DeleteMapping("/delete/employee/{id}")
    public ResponseEntity<Void> eliminarEmpleado(@PathVariable Integer id) throws ServiceException{
        empleadoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/read/employee/{id}")
    public ResponseEntity<EmpleadoDTO> buscarEmpleado(@PathVariable Integer id) throws ServiceException{
        EmpleadoDTO dto =empleadoService.buscar(id);
        return  ResponseEntity.ok(dto);
    }

    @GetMapping("/list/employees")
    public ResponseEntity<List<EmpleadoDTO>> listarEmpleados() throws ServiceException{
        return ResponseEntity.ok(empleadoService.mostrar());
    }
    /*-------------------------------------------------------------------------------------------------------------------*/
    //METODOS DE GESTION DE FACTURACIONES
    @GetMapping("/list/invoices")
    public ResponseEntity<List<FacturacionAdminDTO>> listarFacturas() throws ServiceException{
        List<FacturacionAdminDTO> lista= facturacionService.obtenerHistorialFactura();
        return ResponseEntity.ok(lista);
    }
    //Se utiliza el Patch cuando queremos modificar parcialmente los campos de nuestra entidad
    @PatchMapping("invoice/{id}/payment-status")
    public ResponseEntity<FacturacionAdminDTO> actualizarPago(@PathVariable Integer id, @RequestBody String estado) throws ServiceException{
        FacturacionAdminDTO facturaActualizada= facturacionService.actualizarEstadoPago(id,estado);
        return ResponseEntity.ok(facturaActualizada);
    }
}
