package com.rinconcitochinchano.backend_sistema.repository;

import com.rinconcitochinchano.backend_sistema.entity.Mesas;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MesasRepository extends JpaRepository <Mesas, Integer> {
    List<Mesas> findByEstado(boolean a);
}
