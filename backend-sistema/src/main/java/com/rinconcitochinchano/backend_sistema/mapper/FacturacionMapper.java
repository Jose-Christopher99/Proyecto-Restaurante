package com.rinconcitochinchano.backend_sistema.mapper;

import com.rinconcitochinchano.backend_sistema.dto.DetalleFacturaDTO;
import com.rinconcitochinchano.backend_sistema.dto.FacturacionAdminDTO;
import com.rinconcitochinchano.backend_sistema.entity.DetalleOrden;
import com.rinconcitochinchano.backend_sistema.entity.Facturacion;
import com.rinconcitochinchano.backend_sistema.mapper.base.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FacturacionMapper extends BaseMapper<Facturacion, FacturacionAdminDTO> {
    @Mapping(target = "idOrden", source = "ordenes.idOrden")
    @Mapping(target = "nombreCliente", source = "cliente.nombreCompleto")
    @Mapping(target = "metodoPago", source ="metodoPago.tipoPago")
    @Mapping(target = "detallesVenta", source= "ordenes.detallesOrden", qualifiedByName = "mapOrdenDetallesToFactura")
    FacturacionAdminDTO toDTO (Facturacion factura);

    @Mapping(target = "ordenes", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "metodoPago", ignore = true)
    @Mapping(target = "estadoPago", ignore = true)
    @Mapping(target = "estado", ignore = true)
    Facturacion toEntity (FacturacionAdminDTO dto);

    @Named("mapOrdenDetallesToFactura")
    List<DetalleFacturaDTO> mapOrdenDetallesToFactura(List<DetalleOrden> detalles);

    @Mapping(target = "nombreProducto", source = "productos.nombre")
    @Mapping(target="descuentoAplicado", source = "descuento")
    DetalleFacturaDTO toDetalleFacturaDto(DetalleOrden detalle);
}
