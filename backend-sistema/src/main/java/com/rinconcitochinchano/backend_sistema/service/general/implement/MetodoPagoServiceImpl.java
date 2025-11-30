package com.rinconcitochinchano.backend_sistema.service.general.implement;

import com.rinconcitochinchano.backend_sistema.dto.MetodoPagoDTO;
import com.rinconcitochinchano.backend_sistema.entity.MetodoPago;
import com.rinconcitochinchano.backend_sistema.exception.error.ResourceNotFoundException;
import com.rinconcitochinchano.backend_sistema.mapper.MetodoPagoMapper;
import com.rinconcitochinchano.backend_sistema.repository.MetodoPagoRepository;
import com.rinconcitochinchano.backend_sistema.service.general.service.MetodoPagoService;
import org.hibernate.service.spi.ServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MetodoPagoServiceImpl implements MetodoPagoService {
    private final MetodoPagoRepository metodoPagoRepository;
    private final MetodoPagoMapper metodoPagoMapper;
    private static final Logger log = LoggerFactory.getLogger(MetodoPagoServiceImpl.class);

    public MetodoPagoServiceImpl(MetodoPagoRepository metodoPagoRepository, MetodoPagoMapper metodoPagoMapper){
        this.metodoPagoRepository= metodoPagoRepository;
        this.metodoPagoMapper=metodoPagoMapper;
    }
    @Override
    public MetodoPagoDTO crear(MetodoPagoDTO metodoPagoDTO) throws ServiceException {
        try{
            MetodoPago metodoPago= metodoPagoMapper.toEntity(metodoPagoDTO);
            MetodoPago metodoPagoCreado= metodoPagoRepository.save(metodoPago);
            return metodoPagoMapper.toDTO(metodoPagoCreado);
        }catch (Exception e){
            log.error("Error al crear el Metodo de Pago",e);
            throw new ServiceException("Error al crear el Metodo de Pago",e);
        }
    }

    @Override
    public MetodoPagoDTO buscar(Integer id) throws ServiceException {
        try{
            MetodoPago metodoPago= metodoPagoRepository.findById(id).orElseThrow(
                    ()-> new ResourceNotFoundException("El Metodo de Pago con id "+id+" no existe"));
            return metodoPagoMapper.toDTO(metodoPago);
        }catch (ResourceNotFoundException e){
            throw e;
        }catch (Exception e) {
            throw new ServiceException("Error al buscar el Metodo de Pago con id " + id, e);
        }
    }

    @Override
    public MetodoPagoDTO modificar(Integer id, MetodoPagoDTO metodoPagoDTO) throws ServiceException {
        try{
            MetodoPago metodoPago= metodoPagoRepository.findById(id).orElseThrow(
                    ()-> new ResourceNotFoundException("El Metodo de Pago con id "+id+" no existe o no se encuentra registrado"));
            metodoPago.setTipoPago(metodoPagoDTO.getTipoPago());
            MetodoPago metodoPagoModificado= metodoPagoRepository.save(metodoPago);
            return metodoPagoMapper.toDTO(metodoPagoModificado);
        }catch(ResourceNotFoundException e){
            throw e;
        }catch (Exception e){
            throw new ServiceException("Error al modificar el Metodo de Pago",e);
        }
    }

    @Override
    public void eliminar(Integer id) throws ServiceException {
        try{
            if(!metodoPagoRepository.existsById(id))
                throw new ResourceNotFoundException("El Metodo de Pago con el id "+id+" no existe");
            MetodoPago metodoPago= metodoPagoRepository.findById(id).get();
            metodoPago.setEstado(false);
            MetodoPago metodoPagoEliminado= metodoPagoRepository.save(metodoPago);
            metodoPagoMapper.toDTO(metodoPagoEliminado);
        }catch (ResourceNotFoundException e){
            throw e;
        }catch (Exception e){
            throw new ServiceException("Error al eliminar el Metodo de Pago con id "+id,e);
        }
    }

    @Override
    public List<MetodoPagoDTO> mostrar() throws ServiceException {
        try{
            List<MetodoPago> metodos= metodoPagoRepository.findByEstado(true);
            return metodoPagoMapper.toDTOList(metodos);
        }catch (Exception e){
            throw new ServiceException("Error al listar todos los Metodos de Pago",e);
        }
    }
}
