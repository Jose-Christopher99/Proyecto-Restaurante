package com.rinconcitochinchano.backend_sistema.mapper;

import com.rinconcitochinchano.backend_sistema.dto.RolesDTO;
import com.rinconcitochinchano.backend_sistema.entity.Roles;
import com.rinconcitochinchano.backend_sistema.mapper.base.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RolMapper extends BaseMapper<Roles, RolesDTO> {
    //DTO A ENTITY
    @Mapping(target = "nombreRol", source = "nombreRol")
    Roles toEntity(RolesDTO dto);
    //ENTITY A DTO
    @Mapping(target = "nombreRol", source = "nombreRol")
    RolesDTO toDTO (Roles entity);
}
