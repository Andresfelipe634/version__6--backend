package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "montas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Monta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hembra_id", nullable = false)
    private Bovino hembra;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "toro_id", nullable = false)
    private Bovino toro;
    @Column(name = "fecha_monta", nullable = false)
    private LocalDate fechaMonta;
    @Column(name = "tipo_monta", nullable = false)
    private String tipoMonta;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsable_id", nullable = true)
    private Usuario responsable;
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
