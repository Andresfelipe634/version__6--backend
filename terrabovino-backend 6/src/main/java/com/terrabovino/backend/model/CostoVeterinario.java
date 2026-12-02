package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "costos_veterinarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CostoVeterinario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "finca_id", nullable = false)
    private Finca finca;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = true)
    private Bovino bovino;
    @Column(name = "concepto_servicio", nullable = false, length = 150)
    private String conceptoServicio;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "veterinario_id", nullable = true)
    private Usuario veterinario;
    @Column(name = "fecha_servicio", nullable = false)
    private LocalDate fechaServicio;
    @Column(name = "costo_total", nullable = false)
    private BigDecimal costoTotal;
    @Column(name = "factura_numero", length = 50)
    private String facturaNumero;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
