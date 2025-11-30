package com.rinconcitochinchano.backend_sistema.service.general.implement;

import com.rinconcitochinchano.backend_sistema.exception.error.ResourceNotFoundException;
import com.rinconcitochinchano.backend_sistema.dto.CategoriaDTO;
import com.rinconcitochinchano.backend_sistema.entity.Categorias;
import com.rinconcitochinchano.backend_sistema.mapper.CategoriaMapper;
import com.rinconcitochinchano.backend_sistema.repository.CategoriasRepository;
import com.rinconcitochinchano.backend_sistema.service.general.service.CategoriaService;
import org.hibernate.service.spi.ServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoriaServiceImpl implements CategoriaService {
    private final CategoriasRepository categoriasRepository;
    private final CategoriaMapper categoriaMapper;
    private static final Logger log = LoggerFactory.getLogger(CategoriaServiceImpl.class);

    public CategoriaServiceImpl(CategoriasRepository categoriasRepository, CategoriaMapper categoriaMapper) {
        this.categoriasRepository = categoriasRepository;
        this.categoriaMapper = categoriaMapper;
    }

    @Override
    public CategoriaDTO crear(CategoriaDTO categoriaDTO) throws ServiceException {
        try {
            Categorias categorias= categoriaMapper.toEntity(categoriaDTO);
            Categorias categoriasAlmacenada= categoriasRepository.save(categorias);
            return categoriaMapper.toDTO(categoriasAlmacenada);
        }catch (Exception e){
            log.error("Error al crear la categoria",e);
            throw new ServiceException("Error al crear la categoria",e);
        }
    }

    @Override
    public CategoriaDTO buscar(Integer id) throws ServiceException {
        try{
            Categorias categorias= categoriasRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Categoria con id "+id+" no encontrada"));
            return categoriaMapper.toDTO(categorias);
        }catch (ResourceNotFoundException e){
            throw e;
        }catch (Exception e){
            throw new ServiceException("Error al buscar la categoria con id "+id,e);
        }
    }

    @Override
    public CategoriaDTO modificar(Integer id, CategoriaDTO categoriaDTO) throws ServiceException {
        try{
            Categorias categorias= categoriasRepository.findById(id).orElseThrow(
                    () -> new ResourceNotFoundException("Categoria con id "+id+" no encontrada"));
            categorias.setNombre(categoriaDTO.getNombre());
            //categorias.setEstado(true);
            Categorias categoriasActualizada= categoriasRepository.save(categorias);
            return categoriaMapper.toDTO(categoriasActualizada);
        }catch (ResourceNotFoundException e){
            throw e;
        }catch (Exception e){
            throw new ServiceException("Error al actualizar la categoria con id "+ id,e);
        }
    }

    @Override
    public void eliminar(Integer id) throws ServiceException {
        try{
            if(!categoriasRepository.existsById(id))
                throw new ResourceNotFoundException("Categoría con id " + id + " no encontrada");
            Categorias categorias= categoriasRepository.findById(id).get();
            categorias.setEstado(false);
            Categorias categoriasEliminada= categoriasRepository.save(categorias);
            categoriaMapper.toDTO(categoriasEliminada);
        }catch (ResourceNotFoundException e){
            throw e;
        }catch (Exception e){
            throw new ServiceException("Error al eliminar la categoría con id " + id, e);
        }
    }

    @Override
    public List<CategoriaDTO> mostrar() throws ServiceException {
        try {
            List<Categorias> categorias = categoriasRepository.findByEstado(true);
            return categoriaMapper.toDTOList(categorias);
        } catch (Exception e) {
            throw new ServiceException("Error al listar todas las categorías", e);
        }
    }
}
