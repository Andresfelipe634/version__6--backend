package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.RegistroAlimentacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RegistroAlimentacionRepository extends JpaRepository<RegistroAlimentacion, Long> {
    List<RegistroAlimentacion> findByFincaId(Long fincaId);
}
