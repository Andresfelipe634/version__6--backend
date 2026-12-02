package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "seguimiento_crecimiento")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SeguimientoCrecimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "fecha_evaluacion", nullable = false)
    private LocalDate fechaEvaluacion;
    @Column(name = "altura_cruz_cm", nullable = false)
    private BigDecimal alturaCruzCm;
    @Column(name = "perimetro_toracico_cm", nullable = false)
    private BigDecimal perimetroToracicoCm;
    @Column(name = "peso_estimado_kg", nullable = false)
    private BigDecimal pesoEstimadoKg;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evaluador_id", nullable = true)
    private Usuario evaluador;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
