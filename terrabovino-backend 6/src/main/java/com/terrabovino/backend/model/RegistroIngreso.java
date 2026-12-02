package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "registro_ingresos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegistroIngreso {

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
    @Column(name = "fecha_ingreso", nullable = false)
    private LocalDate fechaIngreso;
    @Column(name = "monto", nullable = false)
    private BigDecimal monto;
    @Column(name = "metodo_pago", nullable = false, length = 50)
    private String metodoPago;
    @Column(name = "referencia_comprobante", length = 50)
    private String referenciaComprobante;
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
