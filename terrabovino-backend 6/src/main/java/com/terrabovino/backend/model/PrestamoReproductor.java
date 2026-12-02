package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "prestamo_reproductores")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrestamoReproductor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "toro_id", nullable = false)
    private Bovino toro;
    @Column(name = "modalidad_prestamo", nullable = false)
    private String modalidadPrestamo;
    @Column(name = "numero_hembras_aprox", nullable = false)
    private Integer numeroHembrasAprox;
    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;
    @Column(name = "fecha_fin", nullable = false)
    private LocalDate fechaFin;
    @Column(name = "guia_movilizacion", nullable = false, length = 50)
    private String guiaMovilizacion;
    @Column(name = "condiciones_acordadas", columnDefinition = "TEXT")
    private String condicionesAcordadas;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
