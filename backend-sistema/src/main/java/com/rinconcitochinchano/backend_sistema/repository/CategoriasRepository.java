package com.rinconcitochinchano.backend_sistema.repository;

import com.rinconcitochinchano.backend_sistema.entity.Categorias;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CategoriasRepository extends JpaRepository <Categorias, Integer> {
    List<Categorias> findByEstado(boolean a);
}
