package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.ProduccionCarne;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProduccionCarneRepository extends JpaRepository<ProduccionCarne, Long> {
    List<ProduccionCarne> findByBovinoId(Long bovinoId);
}
