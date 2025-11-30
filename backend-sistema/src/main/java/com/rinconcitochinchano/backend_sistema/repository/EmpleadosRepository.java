package com.rinconcitochinchano.backend_sistema.repository;

import com.rinconcitochinchano.backend_sistema.entity.Empleados;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EmpleadosRepository extends JpaRepository <Empleados, Integer> {
    boolean existsByNroDoc(String nroDoc);
    List<Empleados> findByEstado(boolean a);
    Optional<Empleados> findByUsuario(String usuario);
}
