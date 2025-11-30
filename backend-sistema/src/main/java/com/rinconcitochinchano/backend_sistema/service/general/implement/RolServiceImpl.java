package com.rinconcitochinchano.backend_sistema.service.general.implement;

import com.rinconcitochinchano.backend_sistema.dto.RolesDTO;
import com.rinconcitochinchano.backend_sistema.entity.Roles;
import com.rinconcitochinchano.backend_sistema.exception.error.ResourceNotFoundException;
import com.rinconcitochinchano.backend_sistema.mapper.RolMapper;
import com.rinconcitochinchano.backend_sistema.repository.RolesRepository;
import com.rinconcitochinchano.backend_sistema.service.general.service.RolService;
import org.hibernate.service.spi.ServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RolServiceImpl implements RolService {
    private final RolesRepository rolesRepository;
    private final RolMapper rolMapper;
    private static final Logger log = LoggerFactory.getLogger(RolServiceImpl.class);

    public RolServiceImpl(RolesRepository rolesRepository, RolMapper rolMapper){
        this.rolesRepository=rolesRepository;
        this.rolMapper=rolMapper;
    }
    @Override
    public RolesDTO crear(RolesDTO dto) throws ServiceException {
        try{
            Roles rol= rolMapper.toEntity(dto);
            Roles rolCreado= rolesRepository.save(rol);
            return rolMapper.toDTO(rolCreado);
        } catch (Exception e) {
            log.error("Error al crear la mesa",e);
            throw new ServiceException("Error al crear el rol del empleado",e);
        }
    }

    @Override
    public RolesDTO buscar(Integer id) throws ServiceException {
        try{
            Roles rol= rolesRepository.findById(id).orElseThrow(
                    ()-> new ResourceNotFoundException("Rol con el id "+id+" no encontrado"));
            return rolMapper.toDTO(rol);
        }catch(ResourceNotFoundException e){
            throw e;
        }catch (Exception e){
            throw new ServiceException("Error al buscar el Rol con id "+id,e);
        }
    }

    @Override
    public RolesDTO modificar(Integer id, RolesDTO dto) throws ServiceException {
        try{
            Roles rol= rolesRepository.findById(id).orElseThrow(
                    ()-> new ResourceNotFoundException("El rol con id "+id+" a modificar no existe"));
            rol.setNombreRol(dto.getNombreRol());
            Roles rolActualizado= rolesRepository.save(rol);
            return rolMapper.toDTO(rolActualizado);
        }catch(ResourceNotFoundException e){
            throw e;
        }catch (Exception e){
            throw new ServiceException("Error al modificar el Rol con id "+id,e);
        }
    }

    @Override
    public void eliminar(Integer id) throws ServiceException {
        try{
            if(!rolesRepository.existsById(id))
                throw new ResourceNotFoundException("El Rol con id "+id+" no existe");
            Roles rol= rolesRepository.findById(id).get();
            rol.setEstado(false);
            Roles rolEliminado= rolesRepository.save(rol);
            rolMapper.toDTO(rolEliminado);
        }catch (ResourceNotFoundException e){
            throw e;
        }catch (Exception e){
            throw new ServiceException("Error al eliminar el Rol con id "+id,e);
        }
    }

    @Override
    public List<RolesDTO> mostrar() throws ServiceException {
        try{
            List<Roles> lista= rolesRepository.findByEstado(true);
            return rolMapper.toDTOList(lista);
        }catch (Exception e){
            throw new ServiceException("Error al listar los Roles",e);
        }
    }
}
