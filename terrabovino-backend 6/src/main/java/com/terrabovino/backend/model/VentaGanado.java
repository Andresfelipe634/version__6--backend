package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "ventas_ganado")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VentaGanado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;
    @Column(name = "fecha_salida", nullable = false)
    private LocalDate fechaSalida;
    @Column(name = "cantidad_cabezas", nullable = false)
    private Integer cantidadCabezas;
    @Column(name = "peso_bascula_kg", nullable = false)
    private BigDecimal pesoBasculaKg;
    @Column(name = "precio_pactado_kg", nullable = false)
    private BigDecimal precioPactadoKg;
    @Column(name = "valor_total_liquidado", nullable = false)
    private BigDecimal valorTotalLiquidado;
    @Column(name = "guia_sanitaria_ica", nullable = false, length = 50)
    private String guiaSanitariaIca;
    @Column(name = "estado_pago", nullable = false)
    private String estadoPago;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vendedor_id", nullable = true)
    private Usuario vendedor;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
