package com.rinconcitochinchano.backend_sistema.service.general.implement;

import com.rinconcitochinchano.backend_sistema.dto.MesaDTO;
import com.rinconcitochinchano.backend_sistema.entity.Mesas;
import com.rinconcitochinchano.backend_sistema.exception.error.ResourceNotFoundException;
import com.rinconcitochinchano.backend_sistema.mapper.MesaMapper;
import com.rinconcitochinchano.backend_sistema.repository.MesasRepository;
import com.rinconcitochinchano.backend_sistema.service.general.service.MesaService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class MesaServiceImpl implements MesaService {
    private final MesasRepository mesasRepository;
    private final MesaMapper mesaMapper;
    private static final Logger log = LoggerFactory.getLogger(MesaServiceImpl.class);

    public MesaServiceImpl(MesasRepository mesasRepository, MesaMapper mesaMapper) {
        this.mesasRepository = mesasRepository;
        this.mesaMapper = mesaMapper;
    }

    @Override
    public MesaDTO crear(MesaDTO mesaDTO) throws ServiceException {
        try{
            Mesas mesa= mesaMapper.toEntity(mesaDTO);
            Mesas mesaCreada= mesasRepository.save(mesa);
            return  mesaMapper.toDTO(mesaCreada);
        }catch(Exception e){
            log.error("Error al crear la Mesa",e);
            throw new ServiceException("Error al crear la Mesa",e);
        }
    }

    @Override
    public MesaDTO buscar(Integer id) throws ServiceException {
        try{
            Mesas mesa= mesasRepository.findById(id).orElseThrow(
                    ()-> new ResourceNotFoundException("Mesa con id "+id+" no encontrada"));
            return mesaMapper.toDTO(mesa);
        }catch(ResourceNotFoundException e){
            throw e;
        }catch(Exception e){
            throw new ServiceException("Error al buscar la mesa con id "+id,e);
        }
    }

    @Override
    public MesaDTO modificar(Integer id, MesaDTO mesaDTO) throws ServiceException {
        try{
            Mesas mesa= mesasRepository.findById(id).orElseThrow(
                    ()->new ResourceNotFoundException("Mesa con id "+id+" no existe"));
            mesa.setNumero(mesaDTO.getNumero());
            mesa.setDisponibilidad(mesaDTO.getDisponibilidad());
            Mesas mesaActualizada= mesasRepository.save(mesa);
            return mesaMapper.toDTO(mesaActualizada);
        }catch(ResourceNotFoundException e){
            throw e;
        }catch(Exception e){
            throw new ServiceException("Error al modificar la mesa con id "+id,e);
        }
    }

    @Override
    public void eliminar(Integer id) throws ServiceException {
        try{
            if(!mesasRepository.existsById(id))
                throw new ResourceNotFoundException("Mesa con id "+id+" no existe");
            Mesas mesa= mesasRepository.findById(id).get();
            mesa.setEstado(false);
            Mesas mesaEliminada= mesasRepository.save(mesa);
            mesaMapper.toDTO(mesaEliminada);
        }catch(ResourceNotFoundException e){
            throw e;
        }catch (Exception e){
            throw new ServiceException("Error al eliminar la mesa con id "+id,e);
        }
    }

    @Override
    public List<MesaDTO> mostrar() throws ServiceException {
        try{
            List<Mesas> mesas= mesasRepository.findByEstado(true);
            return mesaMapper.toDTOList(mesas);
        }catch (Exception e){
            throw new ServiceException("Error al listar todas las Mesas",e);
        }
    }
}
