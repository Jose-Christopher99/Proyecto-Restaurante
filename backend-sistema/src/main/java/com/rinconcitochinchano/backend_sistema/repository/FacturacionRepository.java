package com.rinconcitochinchano.backend_sistema.repository;

import com.rinconcitochinchano.backend_sistema.entity.Facturacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FacturacionRepository extends JpaRepository <Facturacion, Integer> {
    List<Facturacion> findByEstado(boolean a);
}
