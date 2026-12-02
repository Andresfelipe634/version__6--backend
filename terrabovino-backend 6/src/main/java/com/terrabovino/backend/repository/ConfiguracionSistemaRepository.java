package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.ConfiguracionSistema;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ConfiguracionSistemaRepository extends JpaRepository<ConfiguracionSistema, Long> {
    List<ConfiguracionSistema> findByFincaId(Long fincaId);
}
