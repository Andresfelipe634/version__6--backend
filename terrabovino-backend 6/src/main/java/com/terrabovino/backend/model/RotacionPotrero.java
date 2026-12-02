package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "rotaciones_potrero")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RotacionPotrero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "potrero_id", nullable = false)
    private Potrero potrero;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_id", nullable = false)
    private Lote lote;
    @Column(name = "fecha_entrada", nullable = false)
    private LocalDate fechaEntrada;
    @Column(name = "fecha_salida_programada", nullable = false)
    private LocalDate fechaSalidaProgramada;
    @Column(name = "fecha_salida_real")
    private LocalDate fechaSalidaReal;
    @Column(name = "dias_ocupacion")
    private Integer diasOcupacion;
    @Column(name = "dias_descanso_requeridos", nullable = false)
    private Integer diasDescansoRequeridos;
    @Column(name = "estado_pasto_entrada", nullable = false, length = 50)
    private String estadoPastoEntrada;
    @Column(name = "estado_pasto_salida", length = 50)
    private String estadoPastoSalida;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsable_id", nullable = true)
    private Usuario responsable;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
