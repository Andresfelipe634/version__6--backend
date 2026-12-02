package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "servicios_catalogo")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServicioCatalogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "nombre_servicio", nullable = false, length = 100)
    private String nombreServicio;
    @Column(name = "categoria_area", nullable = false, length = 50)
    private String categoriaArea;
    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;
    @Column(name = "tarifa_estimada")
    private BigDecimal tarifaEstimada;
    @Column(name = "disponibilidad", nullable = false)
    private Boolean disponibilidad;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
