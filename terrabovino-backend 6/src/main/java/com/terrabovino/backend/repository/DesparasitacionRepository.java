package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Desparasitacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DesparasitacionRepository extends JpaRepository<Desparasitacion, Long> {
    List<Desparasitacion> findByBovinoId(Long bovinoId);
}
