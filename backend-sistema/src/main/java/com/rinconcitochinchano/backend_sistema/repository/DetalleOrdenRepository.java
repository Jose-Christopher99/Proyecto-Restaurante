package com.rinconcitochinchano.backend_sistema.repository;

import com.rinconcitochinchano.backend_sistema.entity.DetalleOrden;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DetalleOrdenRepository extends JpaRepository <DetalleOrden, Integer> {
    List<DetalleOrden> findByEstado (boolean a);
}