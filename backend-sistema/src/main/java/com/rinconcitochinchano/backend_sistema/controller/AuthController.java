package com.rinconcitochinchano.backend_sistema.controller;

import com.rinconcitochinchano.backend_sistema.dto.JwtResponse;
import com.rinconcitochinchano.backend_sistema.dto.LoginRequest;
import com.rinconcitochinchano.backend_sistema.entity.Empleados;
import com.rinconcitochinchano.backend_sistema.repository.EmpleadosRepository;
import com.rinconcitochinchano.backend_sistema.service.security.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/auth")
public class AuthController {
    private AuthenticationManager authenticationManager;
    private JwtService jwtService;
    private UserDetailsService userDetailsService;
    private EmpleadosRepository empleadosRepository;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService, UserDetailsService userDetailsService, EmpleadosRepository empleadosRepository) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
        this.empleadosRepository = empleadosRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsuario(),
                        request.getContrasena()
                )
        );
        Empleados empleado = empleadosRepository.findByUsuario(request.getUsuario())
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
        String token = jwtService.generateToken(empleado);
        return ResponseEntity.ok(new JwtResponse(token));
    }
}
