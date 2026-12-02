package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "inseminaciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Inseminacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hembra_id", nullable = false)
    private Bovino hembra;
    @Column(name = "codigo_pajilla_toro", nullable = false, length = 50)
    private String codigoPajillaToro;
    @Column(name = "raza_toro", nullable = false, length = 50)
    private String razaToro;
    @Column(name = "fecha_inseminacion", nullable = false)
    private LocalDate fechaInseminacion;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tecnico_inseminador_id", nullable = true)
    private Usuario tecnicoInseminador;
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
