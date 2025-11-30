package com.rinconcitochinchano.backend_sistema.mapper;

import com.rinconcitochinchano.backend_sistema.dto.EmpleadoDTO;
import com.rinconcitochinchano.backend_sistema.entity.Empleados;
import com.rinconcitochinchano.backend_sistema.mapper.base.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EmpleadoMapper extends BaseMapper<Empleados, EmpleadoDTO> {
    @Mapping(target = "roles", ignore = true)
    Empleados toEntity(EmpleadoDTO dto);

    @Mapping(target = "contrasena", ignore = true)
    @Mapping(source = "roles.idRol", target = "idRol")
    @Mapping(source = "roles.nombreRol", target="nombreRol")
    EmpleadoDTO toDTO(Empleados entity);
}