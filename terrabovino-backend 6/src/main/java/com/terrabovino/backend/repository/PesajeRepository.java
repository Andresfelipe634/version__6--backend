package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Pesaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PesajeRepository extends JpaRepository<Pesaje, Long> {
    List<Pesaje> findByBovinoId(Long bovinoId);
}
