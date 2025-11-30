package com.rinconcitochinchano.backend_sistema.service.general.implement;

import com.rinconcitochinchano.backend_sistema.dto.FacturacionAdminDTO;
import com.rinconcitochinchano.backend_sistema.entity.Facturacion;
import com.rinconcitochinchano.backend_sistema.mapper.FacturacionMapper;
import com.rinconcitochinchano.backend_sistema.repository.FacturacionRepository;
import com.rinconcitochinchano.backend_sistema.service.general.service.FacturacionService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FacturacionServiceImpl implements FacturacionService {
    private final FacturacionRepository facturacionRepository;
    private final FacturacionMapper facturacionMapper;

    public FacturacionServiceImpl(FacturacionRepository facturacionRepository,FacturacionMapper facturacionMapper) {
        this.facturacionRepository = facturacionRepository;
        this.facturacionMapper = facturacionMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacturacionAdminDTO> obtenerHistorialFactura() {
        // Ordenar por fecha de emisión y hora de emision descendente
        Sort ordenamiento= Sort.by(Sort.Order.desc("fechaEmision"), Sort.Order.desc("horaEmision"));
        List<Facturacion> facturas = facturacionRepository.findAll(ordenamiento);
        return facturacionMapper.toDTOList(facturas);
    }

    @Override
    @Transactional
    public FacturacionAdminDTO actualizarEstadoPago(Integer id, String estado) {
        Facturacion factura = facturacionRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("Factura Id "+id+" no encontrada"));
        //Validacion para el estado de cobro
        if("CANCELADO".equalsIgnoreCase(factura.getEstadoPago())||"ANULADO".equalsIgnoreCase(factura.getEstadoPago())){
            throw new IllegalStateException("El estado de pago no puede ser modificado");
        }
        //Si el estado de pago no es CANCELADO O ANULADO
        factura.setEstadoPago(estado.toUpperCase());
        Facturacion facturaActualizada= facturacionRepository.save(factura);
        return facturacionMapper.toDTO(facturaActualizada);
    }
}
