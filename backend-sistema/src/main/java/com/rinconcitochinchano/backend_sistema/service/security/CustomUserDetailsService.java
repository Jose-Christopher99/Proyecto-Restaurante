package com.rinconcitochinchano.backend_sistema.service.security;

import com.rinconcitochinchano.backend_sistema.entity.Empleados;
import com.rinconcitochinchano.backend_sistema.repository.EmpleadosRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private EmpleadosRepository empleadosRepository;

    public CustomUserDetailsService(EmpleadosRepository empleadosRepository) {
        this.empleadosRepository = empleadosRepository;
    }
    @Override
    public UserDetails loadUserByUsername(String usuario) throws UsernameNotFoundException {
        Empleados empleado = empleadosRepository.findByUsuario(usuario)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        authorities.add(new SimpleGrantedAuthority("ROLE_" + empleado.getRoles().getNombreRol().toUpperCase()));
        return new org.springframework.security.core.userdetails.User(
                empleado.getUsuario(),
                empleado.getContrasena(),
                authorities
        );
    }
}
