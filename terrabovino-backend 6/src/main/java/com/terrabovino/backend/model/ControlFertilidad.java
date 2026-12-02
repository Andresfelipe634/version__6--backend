package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "control_fertilidad")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ControlFertilidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hembra_id", nullable = false)
    private Bovino hembra;
    @Column(name = "fecha_evaluacion", nullable = false)
    private LocalDate fechaEvaluacion;
    @Column(name = "condicion_uterina", nullable = false, length = 100)
    private String condicionUterina;
    @Column(name = "estado_ovario", nullable = false, length = 100)
    private String estadoOvario;
    @Column(name = "apta_reproduccion", nullable = false)
    private Boolean aptaReproduccion;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "veterinario_id", nullable = true)
    private Usuario veterinario;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
