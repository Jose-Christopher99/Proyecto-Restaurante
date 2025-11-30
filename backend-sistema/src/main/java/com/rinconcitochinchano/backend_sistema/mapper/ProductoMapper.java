package com.rinconcitochinchano.backend_sistema.mapper;

import com.rinconcitochinchano.backend_sistema.dto.ProductoDTO;
import com.rinconcitochinchano.backend_sistema.entity.Productos;
import com.rinconcitochinchano.backend_sistema.mapper.base.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/*@Mapper: Indica a MapStruct que esta interfaz define mapeos entre clases
* componentModel="spring" : genera la implementacion como un bean de Spring para poder usar la inyeccion por constructor a los servicios*/
@Mapper(componentModel = "spring")
public interface ProductoMapper extends BaseMapper<Productos,ProductoDTO> {
    //DTO A ENTITY
    /*@Mapping(target="categorias", ignore = true): Le dice a MapStruct que ignore el campo categoria al convertir
    ProductoDTO a Producto. Esto se usa porque categoria es una relacion @ManytoOne en la entidad.*/
    @Mapping(target="categorias", ignore = true)
    Productos toEntity(ProductoDTO dto);

    //ENTITY A DTO
    /* @Mapping(source="categorias.id", target="idCategoria") : MapStruct toma el id dentro del objeto categoria de la
    entidad y lo coloca en el campo idCategoria del DTO*/
    /* @Mapping(source="categorias.id", target="nombreCategoria") : MapStruct toma el nombre dentro del objeto categoria de la
    entidad y lo coloca en el campo nombreCategoria del DTO*/
    @Mapping(source="categorias.idCategoria", target="idCategoria")
    @Mapping(source="categorias.nombre", target="nombreCategoria")
    ProductoDTO toDTO(Productos entity);
}
