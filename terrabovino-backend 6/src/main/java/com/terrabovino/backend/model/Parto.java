package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "partos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Parto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hembra_id", nullable = false)
    private Bovino hembra;
    @Column(name = "fecha_parto", nullable = false)
    private LocalDate fechaParto;
    @Column(name = "tipo_parto", nullable = false)
    private String tipoParto;
    @Column(name = "numero_crias", nullable = false)
    private Integer numeroCrias;
    @Column(name = "condicion_madre", nullable = false, length = 50)
    private String condicionMadre;
    @Column(name = "asistencia_veterinaria", nullable = false)
    private Boolean asistenciaVeterinaria;
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
