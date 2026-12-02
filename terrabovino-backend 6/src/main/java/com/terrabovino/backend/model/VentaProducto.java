package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "ventas_productos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VentaProducto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;
    @Column(name = "producto", nullable = false, length = 100)
    private String producto;
    @Column(name = "fecha_venta", nullable = false)
    private LocalDate fechaVenta;
    @Column(name = "cantidad", nullable = false)
    private BigDecimal cantidad;
    @Column(name = "unidad_medida", nullable = false, length = 20)
    private String unidadMedida;
    @Column(name = "precio_unitario", nullable = false)
    private BigDecimal precioUnitario;
    @Column(name = "total_facturado", nullable = false)
    private BigDecimal totalFacturado;
    @Column(name = "estado_pago", nullable = false)
    private String estadoPago;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
