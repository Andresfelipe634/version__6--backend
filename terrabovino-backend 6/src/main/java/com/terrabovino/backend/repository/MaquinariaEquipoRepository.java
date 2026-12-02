package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.MaquinariaEquipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MaquinariaEquipoRepository extends JpaRepository<MaquinariaEquipo, Long> {
    List<MaquinariaEquipo> findByFincaId(Long fincaId);
}
