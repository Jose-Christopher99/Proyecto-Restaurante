package com.rinconcitochinchano.backend_sistema.mapper;

import com.rinconcitochinchano.backend_sistema.dto.CategoriaDTO;
import com.rinconcitochinchano.backend_sistema.entity.Categorias;
import com.rinconcitochinchano.backend_sistema.mapper.base.BaseMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoriaMapper extends BaseMapper<Categorias, CategoriaDTO> {
    //DTO A ENTITY
    Categorias toEntity(CategoriaDTO dto);
    //ENTITY A DTO
    CategoriaDTO toDTO(Categorias entity);
}