package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "registro_alimentacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegistroAlimentacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "finca_id", nullable = false)
    private Finca finca;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_id", nullable = true)
    private Lote lote;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "potrero_id", nullable = true)
    private Potrero potrero;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "insumo_id", nullable = false)
    private Insumo insumo;
    @Column(name = "fecha_suministro", nullable = false)
    private LocalDate fechaSuministro;
    @Column(name = "cantidad_suministrada", nullable = false)
    private BigDecimal cantidadSuministrada;
    @Column(name = "unidad_medida", nullable = false, length = 20)
    private String unidadMedida;
    @Column(name = "costo_total", nullable = false)
    private BigDecimal costoTotal;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsable_id", nullable = true)
    private Usuario responsable;
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
