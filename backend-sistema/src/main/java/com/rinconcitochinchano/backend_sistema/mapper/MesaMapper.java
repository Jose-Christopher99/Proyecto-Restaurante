package com.rinconcitochinchano.backend_sistema.mapper;

import com.rinconcitochinchano.backend_sistema.dto.MesaDTO;
import com.rinconcitochinchano.backend_sistema.entity.Mesas;
import com.rinconcitochinchano.backend_sistema.mapper.base.BaseMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MesaMapper extends BaseMapper<Mesas, MesaDTO> {
    Mesas toEntity (MesaDTO dto);
    MesaDTO toDTO (Mesas entity);
}
