package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "aplicacion_vitaminas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AplicacionVitamina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "producto_vitamina", nullable = false, length = 100)
    private String productoVitamina;
    @Column(name = "dosis_ml", nullable = false)
    private BigDecimal dosisMl;
    @Column(name = "fecha_aplicacion", nullable = false)
    private LocalDate fechaAplicacion;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsable_id", nullable = true)
    private Usuario responsable;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
