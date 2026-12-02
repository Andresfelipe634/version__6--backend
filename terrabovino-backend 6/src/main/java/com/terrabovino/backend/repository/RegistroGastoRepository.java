package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.RegistroGasto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RegistroGastoRepository extends JpaRepository<RegistroGasto, Long> {
    List<RegistroGasto> findByFincaId(Long fincaId);
}
