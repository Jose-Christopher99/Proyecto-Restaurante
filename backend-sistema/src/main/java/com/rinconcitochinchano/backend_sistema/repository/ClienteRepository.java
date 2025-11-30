package com.rinconcitochinchano.backend_sistema.repository;

import com.rinconcitochinchano.backend_sistema.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClienteRepository extends JpaRepository <Cliente, Integer> {
    boolean existsByNroDoc(String nroDoc);
    List<Cliente> findByEstado (boolean a);
}
