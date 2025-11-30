package com.rinconcitochinchano.backend_sistema.mapper;

import com.rinconcitochinchano.backend_sistema.dto.ClienteDTO;
import com.rinconcitochinchano.backend_sistema.entity.Cliente;
import com.rinconcitochinchano.backend_sistema.mapper.base.BaseMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClienteMapper extends BaseMapper<Cliente, ClienteDTO> {
    Cliente toEntity(ClienteDTO dto);
    ClienteDTO toDTO(Cliente entity);
}
