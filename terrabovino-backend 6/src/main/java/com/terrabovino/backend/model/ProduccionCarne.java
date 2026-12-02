package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "produccion_carne")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProduccionCarne {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_id", nullable = true)
    private Lote lote;
    @Column(name = "fecha_evaluacion", nullable = false)
    private LocalDate fechaEvaluacion;
    @Column(name = "peso_actual_kg", nullable = false)
    private BigDecimal pesoActualKg;
    @Column(name = "peso_objetivo_kg", nullable = false)
    private BigDecimal pesoObjetivoKg;
    @Column(name = "ganancia_media_diaria_g", nullable = false)
    private BigDecimal gananciaMediaDiariaG;
    @Column(name = "rendimiento_canal_estimado_pct")
    private BigDecimal rendimientoCanalEstimadoPct;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
