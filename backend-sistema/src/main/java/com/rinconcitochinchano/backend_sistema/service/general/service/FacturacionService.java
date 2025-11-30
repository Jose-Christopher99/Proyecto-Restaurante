package com.rinconcitochinchano.backend_sistema.service.general.service;

import com.rinconcitochinchano.backend_sistema.dto.FacturacionAdminDTO;

import java.util.List;

public interface FacturacionService {
    List<FacturacionAdminDTO> obtenerHistorialFactura();
    FacturacionAdminDTO actualizarEstadoPago(Integer id, String estado);
}
