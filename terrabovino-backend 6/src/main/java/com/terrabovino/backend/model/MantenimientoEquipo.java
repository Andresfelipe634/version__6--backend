package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "mantenimiento_equipos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MantenimientoEquipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "equipo_id", nullable = false)
    private MaquinariaEquipo equipo;
    @Column(name = "tipo_mantenimiento", nullable = false)
    private String tipoMantenimiento;
    @Column(name = "fecha_mantenimiento", nullable = false)
    private LocalDate fechaMantenimiento;
    @Column(name = "descripcion_trabajo", nullable = false, columnDefinition = "TEXT")
    private String descripcionTrabajo;
    @Column(name = "costo_mantenimiento", nullable = false)
    private BigDecimal costoMantenimiento;
    @Column(name = "tecnico_responsable", nullable = false, length = 100)
    private String tecnicoResponsable;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
