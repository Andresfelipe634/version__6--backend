package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "registro_gastos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegistroGasto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "finca_id", nullable = false)
    private Finca finca;
    @Column(name = "concepto", nullable = false, length = 150)
    private String concepto;
    @Column(name = "categoria", nullable = false)
    private String categoria;
    @Column(name = "fecha_gasto", nullable = false)
    private LocalDate fechaGasto;
    @Column(name = "monto", nullable = false)
    private BigDecimal monto;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proveedor_id", nullable = true)
    private Proveedor proveedor;
    @Column(name = "metodo_pago", nullable = false, length = 50)
    private String metodoPago;
    @Column(name = "referencia_comprobante", length = 50)
    private String referenciaComprobante;
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
