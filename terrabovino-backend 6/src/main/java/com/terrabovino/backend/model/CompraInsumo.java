package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "compras_insumos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompraInsumo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proveedor_id", nullable = false)
    private Proveedor proveedor;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "insumo_id", nullable = false)
    private Insumo insumo;
    @Column(name = "fecha_compra", nullable = false)
    private LocalDate fechaCompra;
    @Column(name = "cantidad", nullable = false)
    private BigDecimal cantidad;
    @Column(name = "precio_unitario", nullable = false)
    private BigDecimal precioUnitario;
    @Column(name = "costo_total", nullable = false)
    private BigDecimal costoTotal;
    @Column(name = "numero_factura", nullable = false, length = 50)
    private String numeroFactura;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
