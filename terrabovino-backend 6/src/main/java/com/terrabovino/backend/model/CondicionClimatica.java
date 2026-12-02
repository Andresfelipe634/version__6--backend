package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "condiciones_climaticas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CondicionClimatica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "finca_id", nullable = false)
    private Finca finca;
    @Column(name = "fecha_registro", nullable = false)
    private LocalDate fechaRegistro;
    @Column(name = "temperatura_c", nullable = false)
    private BigDecimal temperaturaC;
    @Column(name = "precipitacion_mm", nullable = false)
    private BigDecimal precipitacionMm;
    @Column(name = "humedad_relativa_pct")
    private BigDecimal humedadRelativaPct;
    @Column(name = "velocidad_viento_kmh")
    private BigDecimal velocidadVientoKmh;
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
