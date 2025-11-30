package com.rinconcitochinchano.backend_sistema.mapper;

import com.rinconcitochinchano.backend_sistema.dto.MetodoPagoDTO;
import com.rinconcitochinchano.backend_sistema.entity.MetodoPago;
import com.rinconcitochinchano.backend_sistema.mapper.base.BaseMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MetodoPagoMapper extends BaseMapper<MetodoPago, MetodoPagoDTO> {
    MetodoPago toEntity(MetodoPagoDTO metodoPagoDTO);
    MetodoPagoDTO toDTO (MetodoPago entity);
}
