package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.RegistroIngreso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RegistroIngresoRepository extends JpaRepository<RegistroIngreso, Long> {
    List<RegistroIngreso> findByFincaId(Long fincaId);
}
