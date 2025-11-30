package com.rinconcitochinchano.backend_sistema.service.general.implement;

import com.rinconcitochinchano.backend_sistema.dto.EmpleadoDTO;
import com.rinconcitochinchano.backend_sistema.entity.Empleados;
import com.rinconcitochinchano.backend_sistema.entity.Roles;
import com.rinconcitochinchano.backend_sistema.exception.error.ResourceNotFoundException;
import com.rinconcitochinchano.backend_sistema.mapper.EmpleadoMapper;
import com.rinconcitochinchano.backend_sistema.repository.EmpleadosRepository;
import com.rinconcitochinchano.backend_sistema.repository.RolesRepository;
import com.rinconcitochinchano.backend_sistema.service.general.service.EmpleadoService;
import org.hibernate.service.spi.ServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {
    private final EmpleadosRepository empleadosRepository;
    private final EmpleadoMapper empleadoMapper;
    private final RolesRepository rolesRepository;
    private PasswordEncoder passwordEncoder;
    private static final Logger log = LoggerFactory.getLogger(EmpleadoServiceImpl.class);

    public EmpleadoServiceImpl(EmpleadosRepository empleadosRepository,
                               EmpleadoMapper empleadoMapper,
                               RolesRepository rolesRepository,
                               PasswordEncoder passwordEncoder) {
        this.empleadosRepository = empleadosRepository;
        this.empleadoMapper = empleadoMapper;
        this.rolesRepository = rolesRepository;
        this.passwordEncoder=passwordEncoder;
    }

    @Override
    public EmpleadoDTO crear(EmpleadoDTO empleadoDTO) throws ServiceException {
        try{
            if(empleadosRepository.existsByNroDoc(empleadoDTO.getNroDoc())){
                throw new ServiceException("El N° de documento introducido ya se encuentra registrado");
            }
            Roles rol= rolesRepository.findById(empleadoDTO.getIdRol()).orElseThrow(
                    ()->new ResourceNotFoundException("El Rol ingresado no se encuentra registrado o no existe"));
            Empleados empleado= empleadoMapper.toEntity(empleadoDTO);
            empleado.setRoles(rol);
            empleado.generarUsuario();
            empleado.generarContrasena();
            String contra= empleado.getContrasena();
            empleado.setContrasena(passwordEncoder.encode(contra));
            Empleados empleadoCreado=empleadosRepository.save(empleado);
            return empleadoMapper.toDTO(empleadoCreado);
        }catch (Exception e){
            log.error("Error al crear al Empleado",e);
            throw new ServiceException("Error al crear al Empleado",e);
        }
    }

    @Override
    public EmpleadoDTO buscar(Integer id) throws ServiceException {
        try{
            Empleados empleado= empleadosRepository.findById(id).orElseThrow(
                    ()-> new ResourceNotFoundException("El Empleado con id "+id+" no se encuentra registrado"));
            return empleadoMapper.toDTO(empleado);
        }catch (ResourceNotFoundException e){
            throw e;
        }catch (Exception e){
            throw  new ServiceException("Error al buscar el Empleado con id "+id,e);
        }
    }

    @Override
    public EmpleadoDTO modificar(Integer id, EmpleadoDTO empleadoDTO) throws ServiceException {
        try{
            Empleados empleado= empleadosRepository.findById(id).orElseThrow(
                    ()-> new ResourceNotFoundException("El Empleado con id "+id+" no se encuentra registrado"));
            Roles rol= rolesRepository.findById(empleadoDTO.getIdRol()).orElseThrow(
                    ()-> new ResourceNotFoundException("El Rol no se encuentra registrado"));
            String contra= empleadoDTO.getContrasena();
            empleado.setNroDoc(empleadoDTO.getNroDoc());
            empleado.setTipoDoc(empleadoDTO.getTipoDoc());
            empleado.setNombre(empleadoDTO.getNombre());
            empleado.setApellidoP(empleadoDTO.getApellidoP());
            empleado.setApellidoM(empleadoDTO.getApellidoM());
            empleado.setTelefono(empleadoDTO.getTelefono());
            empleado.setUsuario(empleadoDTO.getUsuario());
            empleado.setRoles(rol);
            if(contra!=null){
                empleado.setContrasena(passwordEncoder.encode(contra));
            }
            Empleados empleadoModificado= empleadosRepository.save(empleado);
            return empleadoMapper.toDTO(empleadoModificado);
        }catch(ResourceNotFoundException e){
            throw e;
        }catch (Exception e){
            throw new ServiceException("Error al actualizar los datos del empleado con id "+id,e);
        }
    }

    @Override
    public void eliminar(Integer id) throws ServiceException {
        try{
            if(!empleadosRepository.existsById(id))
                throw new ResourceNotFoundException("El empleado con id "+id+" no se encuentra registrado");
            Empleados empleado= empleadosRepository.findById(id).get();
            empleado.setEstado(false);
            Empleados empleadoEliminado= empleadosRepository.save(empleado);
            empleadoMapper.toDTO(empleadoEliminado);
        }catch (ResourceNotFoundException e){
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar al empleado con id "+id,e);
        }
    }

    @Override
    public List<EmpleadoDTO> mostrar() throws ServiceException {
        try{
            List<Empleados> list= empleadosRepository.findByEstado(true);
            return empleadoMapper.toDTOList(list);
        }catch (Exception e){
            throw new ServiceException ("Error al listar a todos los empleados",e);
        }
    }
}