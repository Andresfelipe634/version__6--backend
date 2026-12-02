package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.MovimientoGanado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MovimientoGanadoRepository extends JpaRepository<MovimientoGanado, Long> {
    List<MovimientoGanado> findByBovinoId(Long bovinoId);
}
