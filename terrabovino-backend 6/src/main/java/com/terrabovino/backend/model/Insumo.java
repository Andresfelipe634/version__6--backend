package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "insumos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Insumo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "finca_id", nullable = false)
    private Finca finca;
    @Column(name = "codigo_insumo", nullable = false, unique = true, length = 30)
    private String codigoInsumo;
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;
    @Column(name = "categoria", nullable = false)
    private String categoria;
    @Column(name = "unidad_medida", nullable = false, length = 20)
    private String unidadMedida;
    @Column(name = "stock_actual", nullable = false)
    private BigDecimal stockActual;
    @Column(name = "stock_minimo", nullable = false)
    private BigDecimal stockMinimo;
    @Column(name = "precio_unitario", nullable = false)
    private BigDecimal precioUnitario;
    @Column(name = "fecha_vencimiento")
    private LocalDate fechaVencimiento;
    @Column(name = "lote_fabricante", length = 50)
    private String loteFabricante;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
