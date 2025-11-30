package com.rinconcitochinchano.backend_sistema.service.general.implement;

import com.rinconcitochinchano.backend_sistema.dto.ProductoDTO;
import com.rinconcitochinchano.backend_sistema.entity.Categorias;
import com.rinconcitochinchano.backend_sistema.entity.Productos;
import com.rinconcitochinchano.backend_sistema.exception.error.ResourceNotFoundException;
import com.rinconcitochinchano.backend_sistema.mapper.ProductoMapper;
import com.rinconcitochinchano.backend_sistema.repository.CategoriasRepository;
import com.rinconcitochinchano.backend_sistema.repository.ProductosRepository;
import com.rinconcitochinchano.backend_sistema.service.general.service.ProductosService;
import org.hibernate.service.spi.ServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductosServiceImpl implements ProductosService {
    private final ProductosRepository productosRepository;
    private final ProductoMapper productoMapper;
    private final CategoriasRepository categoriasRepository;
    private static final Logger log = LoggerFactory.getLogger(CategoriaServiceImpl.class);

    public ProductosServiceImpl(ProductosRepository productosRepository, ProductoMapper productoMapper,CategoriasRepository categoriasRepository) {
        this.productosRepository = productosRepository;
        this.productoMapper=productoMapper;
        this.categoriasRepository=categoriasRepository;
    }

    @Override
    public ProductoDTO crear(ProductoDTO productoDTO) throws ServiceException {
        try{
            Categorias categoria= categoriasRepository.findById(productoDTO.getIdCategoria()).orElseThrow(
                    ()-> new ResourceNotFoundException("Categoria no encontrada"));
            Productos producto= productoMapper.toEntity(productoDTO);
            producto.setCategorias(categoria);
            Productos newProducto= productosRepository.save(producto);
            return productoMapper.toDTO(newProducto);
        }catch(Exception e){
            log.error("Error al crear el producto",e);
            throw new ServiceException("Error al crear el producto",e);
        }
    }

    @Override
    public ProductoDTO buscar(Integer id) throws ServiceException {
        try{
            Productos productos= productosRepository.findById(id).orElseThrow(
                    ()-> new ResourceNotFoundException("El producto con id "+id+" no se encuentra registrado"));
            return  productoMapper.toDTO(productos);
        }catch (ResourceNotFoundException e){
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al leer el producto con id "+id,e);
        }
    }

    @Override
    public ProductoDTO modificar(Integer id, ProductoDTO productoDTO) throws ServiceException {
        try{
            Productos productos= productosRepository.findById(id).orElseThrow(
                    ()-> new ResourceNotFoundException("El producto con id "+id+" no se encuentra registrado"));
            Categorias categorias= categoriasRepository.findById(productoDTO.getIdCategoria()).orElseThrow(
                    ()-> new ResourceNotFoundException("Categoria no encontrada"));
            productos.setNombre(productoDTO.getNombre());
            productos.setDescripcion(productoDTO.getDescripcion());
            productos.setImagen(productoDTO.getImagen());
            productos.setStock(productoDTO.getStock());
            productos.setPrecioUni(productoDTO.getPrecioUni());
            productos.setCategorias(categorias);
            Productos newProducto=productosRepository.save(productos);
            return productoMapper.toDTO(newProducto);
        }catch (ResourceNotFoundException e){
            throw e;
        }catch (Exception e){
            throw new ServiceException("Error al actulizar el producto con id "+id,e);
        }
    }

    @Override
    public void eliminar(Integer id) throws ServiceException {
        try{
            if(!productosRepository.existsById(id))
                throw new ResourceNotFoundException("El producto con id "+id+ " no ha sido encontrado");
            Productos  productos= productosRepository.findById(id).get();
            productos.setEstado(false);
            Productos productosEliminado= productosRepository.save(productos);
            productoMapper.toDTO(productosEliminado);
        }catch (ResourceNotFoundException e){
            throw e;
        }catch (Exception e){
            throw new ServiceException("Error al eliminar el producto con id "+id,e);
        }
    }

    @Override
    public List<ProductoDTO> mostrar() throws ServiceException {
        try{
            List<Productos> productos= productosRepository.findByEstado(true);
            return productoMapper.toDTOList(productos);
        }catch (Exception e){
            throw new ServiceException("Error al listar todos los productos",e);
        }
    }
}
