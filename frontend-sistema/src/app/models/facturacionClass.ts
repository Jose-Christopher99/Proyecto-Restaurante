import { DetalleFactura } from "./detalleFacturaClass";

export class Facturacion {
  idFacturacion?: number;
  idOrden?: number;
  comprobante?:string;
  nombreCliente?:string;
  metodoPago?:string;
  fechaEmision?:string;
  horaEmision?:string;
  montoTotal?: number;
  estadoPago?: string;
  detallesVenta: DetalleFactura[]=[];
}
