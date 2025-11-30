package com.rinconcitochinchano.backend_sistema.mapper.base;

import java.util.List;

/*Esta es una interfaz generica que me permite la reutilizacion de los metodos en diferentes mapper
para definir las conversiones de una entidad a un DTO y viceversa*/
public interface BaseMapper<E,DTO> {
    DTO toDTO(E entity);
    E toEntity(DTO dto);
    List<DTO> toDTOList (List<E> entities);
    List<E> toEntityList (List<DTO> dto);
}
