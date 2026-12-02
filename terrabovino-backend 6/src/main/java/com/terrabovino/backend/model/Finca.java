package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "fincas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Finca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;
    @Column(name = "municipio", nullable = false, length = 100)
    private String municipio;
    @Column(name = "area_hectareas", nullable = false)
    private BigDecimal areaHectareas;
    @Column(name = "proposito", nullable = false, length = 50)
    private String proposito;
    @Column(name = "responsable", nullable = false, length = 100)
    private String responsable;
    @Column(name = "estado", nullable = false, length = 20)
    private String estado;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
