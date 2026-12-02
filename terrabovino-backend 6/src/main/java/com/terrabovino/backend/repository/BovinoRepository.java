package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Bovino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BovinoRepository extends JpaRepository<Bovino, Long> {
    List<Bovino> findByFincaId(Long fincaId);
    java.util.Optional<Bovino> findByNumeroArete(String numeroArete);
}
