package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "certificados_sanitarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CertificadoSanitario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "numero_certificado", nullable = false, unique = true, length = 50)
    private String numeroCertificado;
    @Column(name = "entidad_emisora", nullable = false, length = 100)
    private String entidadEmisora;
    @Column(name = "fecha_emision", nullable = false)
    private LocalDate fechaEmision;
    @Column(name = "fecha_vencimiento", nullable = false)
    private LocalDate fechaVencimiento;
    @Column(name = "finalidad", nullable = false, length = 100)
    private String finalidad;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
