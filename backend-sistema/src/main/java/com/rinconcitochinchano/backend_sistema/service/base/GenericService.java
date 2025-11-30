package com.rinconcitochinchano.backend_sistema.service.base;

import org.hibernate.service.spi.ServiceException;
import java.util.List;

public interface GenericService <E,DTO,ID>{
    DTO crear(DTO dto) throws ServiceException;
    DTO buscar(ID id) throws ServiceException;
    DTO modificar(ID id, DTO dto) throws ServiceException;
    void eliminar(ID id) throws ServiceException;
    List<DTO> mostrar() throws ServiceException;
}
