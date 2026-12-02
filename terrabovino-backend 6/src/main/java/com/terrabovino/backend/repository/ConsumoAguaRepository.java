package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.ConsumoAgua;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ConsumoAguaRepository extends JpaRepository<ConsumoAgua, Long> {
    List<ConsumoAgua> findByFincaId(Long fincaId);
}
