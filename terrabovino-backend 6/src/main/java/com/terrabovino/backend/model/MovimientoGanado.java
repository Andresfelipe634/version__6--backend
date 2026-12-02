package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "movimientos_ganado")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovimientoGanado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "tipo_movimiento", nullable = false, length = 50)
    private String tipoMovimiento;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "potrero_origen_id", nullable = true)
    private Potrero potreroOrigen;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "potrero_destino_id", nullable = true)
    private Potrero potreroDestino;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_origen_id", nullable = true)
    private Lote loteOrigen;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_destino_id", nullable = true)
    private Lote loteDestino;
    @Column(name = "fecha_movimiento", nullable = false)
    private LocalDateTime fechaMovimiento;
    @Column(name = "motivo", nullable = false, length = 255)
    private String motivo;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsable_id", nullable = true)
    private Usuario responsable;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
