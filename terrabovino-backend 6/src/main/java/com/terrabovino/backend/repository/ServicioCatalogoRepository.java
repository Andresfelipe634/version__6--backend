package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.ServicioCatalogo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ServicioCatalogoRepository extends JpaRepository<ServicioCatalogo, Long> {
}
