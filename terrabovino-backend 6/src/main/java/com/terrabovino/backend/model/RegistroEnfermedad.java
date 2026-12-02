package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "registro_enfermedades")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegistroEnfermedad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "enfermedad_nombre", nullable = false, length = 100)
    private String enfermedadNombre;
    @Column(name = "fecha_deteccion", nullable = false)
    private LocalDate fechaDeteccion;
    @Column(name = "severidad", nullable = false)
    private String severidad;
    @Column(name = "requiere_aislamiento", nullable = false)
    private Boolean requiereAislamiento;
    @Column(name = "signos_clinicos", nullable = false, columnDefinition = "TEXT")
    private String signosClinicos;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reportado_por_id", nullable = true)
    private Usuario reportadoPor;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
