package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "maquinaria_equipos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MaquinariaEquipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "finca_id", nullable = false)
    private Finca finca;
    @Column(name = "nombre_equipo", nullable = false, length = 100)
    private String nombreEquipo;
    @Column(name = "marca_modelo", nullable = false, length = 100)
    private String marcaModelo;
    @Column(name = "numero_serie", length = 50)
    private String numeroSerie;
    @Column(name = "fecha_adquisicion", nullable = false)
    private LocalDate fechaAdquisicion;
    @Column(name = "estado_operativo", nullable = false)
    private String estadoOperativo;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
