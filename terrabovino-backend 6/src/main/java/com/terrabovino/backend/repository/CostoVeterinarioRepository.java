package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.CostoVeterinario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CostoVeterinarioRepository extends JpaRepository<CostoVeterinario, Long> {
    List<CostoVeterinario> findByFincaId(Long fincaId);
    List<CostoVeterinario> findByBovinoId(Long bovinoId);
}
