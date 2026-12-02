package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.ControlVeterinario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ControlVeterinarioRepository extends JpaRepository<ControlVeterinario, Long> {
    List<ControlVeterinario> findByBovinoId(Long bovinoId);
}
