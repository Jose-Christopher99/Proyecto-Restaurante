package com.rinconcitochinchano.backend_sistema.service.general.implement;

import com.rinconcitochinchano.backend_sistema.dto.ClienteDTO;
import com.rinconcitochinchano.backend_sistema.entity.Cliente;
import com.rinconcitochinchano.backend_sistema.exception.error.ResourceNotFoundException;
import com.rinconcitochinchano.backend_sistema.mapper.ClienteMapper;
import com.rinconcitochinchano.backend_sistema.repository.ClienteRepository;
import com.rinconcitochinchano.backend_sistema.service.general.service.ClienteService;
import org.hibernate.service.spi.ServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {
    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;
    private static final Logger log = LoggerFactory.getLogger(ClienteServiceImpl.class);

    public ClienteServiceImpl (ClienteRepository clienteRepository, ClienteMapper clienteMapper){
        this.clienteRepository=clienteRepository;
        this.clienteMapper=clienteMapper;
    }

    @Override
    public ClienteDTO crear(ClienteDTO dto) throws ServiceException {
        try{
            if(clienteRepository.existsByNroDoc(dto.getNroDoc())){
                throw new ResourceNotFoundException("El N° de documento ingresado ya se encuentra registrado");
            }
            Cliente cliente= clienteMapper.toEntity(dto);
            Cliente clienteCreado= clienteRepository.save(cliente);
            return clienteMapper.toDTO(clienteCreado);
        }catch (Exception e){
            log.error("Error al registrar al cliente");
            throw new ServiceException("Error al registrar al cliente",e);
        }
    }

    @Override
    public ClienteDTO buscar(Integer id) throws ServiceException {
        try{
            Cliente cliente= clienteRepository.findById(id).orElseThrow(
                    ()-> new ResourceNotFoundException("Cliente con id "+id+" no encontrado"));
            return clienteMapper.toDTO(cliente);
        }catch (ResourceNotFoundException e){
            throw e;
        }catch (Exception e){
            throw new ServiceException("Error al buscar al Cliente con id "+id,e);
        }
    }

    @Override
    public ClienteDTO modificar(Integer id, ClienteDTO dto) throws ServiceException {
        try{
            Cliente cliente= clienteRepository.findById(id).orElseThrow(
                    ()-> new ResourceNotFoundException("Cliente con id "+id+" no encontrado"));
            cliente.setNombre(dto.getNombre());
            cliente.setApellidoP(dto.getApellidoP());
            cliente.setApellidoM(dto.getApellidoM());
            cliente.setNroDoc(dto.getNroDoc());
            cliente.setTipoDoc(dto.getTipoDoc());
            cliente.setTelefono(dto.getTelefono());
            cliente.setDireccion(dto.getDireccion());
            cliente.setReferencia(dto.getReferencia());
            Cliente clienteModificado= clienteRepository.save(cliente);
            return  clienteMapper.toDTO(clienteModificado);
        }catch (ResourceNotFoundException e){
            throw e;
        }catch (Exception e){
            throw new ServiceException("Error al modificar los datos del CLiente",e);
        }
    }

    @Override
    public void eliminar(Integer id) throws ServiceException {
        try{
            if(!clienteRepository.existsById(id))
                throw new ResourceNotFoundException("El cliente con id "+id+" no se encuentra registrado");
            Cliente cliente= clienteRepository.findById(id).get();
            cliente.setEstado(false);
            Cliente clienteEliminado=clienteRepository.save(cliente);
            clienteMapper.toDTO(clienteEliminado);
        }catch (ResourceNotFoundException e){
            throw e;
        }catch (Exception e){
            throw new ServiceException("Error al eliminar al Cliente con id "+id,e);
        }
    }

    @Override
    public List<ClienteDTO> mostrar() throws ServiceException {
        try{
            List<Cliente> list= clienteRepository.findByEstado(true);
            return clienteMapper.toDTOList(list);
        }catch (Exception e){
            throw new ServiceException("Error al listar a todos los Clientes registrados",e);
        }
    }
}
