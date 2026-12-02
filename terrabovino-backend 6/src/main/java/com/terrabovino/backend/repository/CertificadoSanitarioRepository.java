package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.CertificadoSanitario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CertificadoSanitarioRepository extends JpaRepository<CertificadoSanitario, Long> {
    List<CertificadoSanitario> findByBovinoId(Long bovinoId);
}
