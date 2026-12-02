package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "pesajes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pesaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "fecha_pesaje", nullable = false)
    private LocalDate fechaPesaje;
    @Column(name = "peso_kg", nullable = false)
    private BigDecimal pesoKg;
    @Column(name = "ganancia_diaria_kg")
    private BigDecimal gananciaDiariaKg;
    @Column(name = "condicion_corporal")
    private BigDecimal condicionCorporal;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsable_id", nullable = true)
    private Usuario responsable;
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
