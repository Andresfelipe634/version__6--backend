package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "otros_productos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OtroProducto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "finca_id", nullable = false)
    private Finca finca;
    @Column(name = "producto_nombre", nullable = false, length = 100)
    private String productoNombre;
    @Column(name = "fecha_recoleccion", nullable = false)
    private LocalDate fechaRecoleccion;
    @Column(name = "cantidad", nullable = false)
    private BigDecimal cantidad;
    @Column(name = "unidad_medida", nullable = false, length = 20)
    private String unidadMedida;
    @Column(name = "destino_uso", nullable = false, length = 100)
    private String destinoUso;
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
