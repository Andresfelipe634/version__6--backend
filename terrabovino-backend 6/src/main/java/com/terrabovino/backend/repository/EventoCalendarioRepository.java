package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.EventoCalendario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EventoCalendarioRepository extends JpaRepository<EventoCalendario, Long> {
    List<EventoCalendario> findByFincaId(Long fincaId);
    List<EventoCalendario> findByBovinoId(Long bovinoId);
}
