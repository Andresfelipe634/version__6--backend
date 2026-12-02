package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "compras_ganado")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompraGanado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proveedor_id", nullable = false)
    private Proveedor proveedor;
    @Column(name = "fecha_compra", nullable = false)
    private LocalDate fechaCompra;
    @Column(name = "cantidad_cabezas", nullable = false)
    private Integer cantidadCabezas;
    @Column(name = "peso_total_kg", nullable = false)
    private BigDecimal pesoTotalKg;
    @Column(name = "precio_por_kg", nullable = false)
    private BigDecimal precioPorKg;
    @Column(name = "valor_total", nullable = false)
    private BigDecimal valorTotal;
    @Column(name = "guia_sanitaria_ica", nullable = false, length = 50)
    private String guiaSanitariaIca;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "comprador_id", nullable = true)
    private Usuario comprador;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
