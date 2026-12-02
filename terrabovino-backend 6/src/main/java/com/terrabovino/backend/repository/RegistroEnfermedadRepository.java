package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.RegistroEnfermedad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RegistroEnfermedadRepository extends JpaRepository<RegistroEnfermedad, Long> {
    List<RegistroEnfermedad> findByBovinoId(Long bovinoId);
}
