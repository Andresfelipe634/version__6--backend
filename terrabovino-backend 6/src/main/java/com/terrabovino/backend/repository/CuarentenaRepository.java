package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Cuarentena;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CuarentenaRepository extends JpaRepository<Cuarentena, Long> {
    List<Cuarentena> findByBovinoId(Long bovinoId);
}
