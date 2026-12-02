package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "actividades")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Actividad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "finca_id", nullable = false)
    private Finca finca;
    @Column(name = "codigo_identificador", nullable = false, unique = true, length = 30)
    private String codigoIdentificador;
    @Column(name = "titulo", nullable = false, length = 100)
    private String titulo;
    @Column(name = "categoria", nullable = false, length = 50)
    private String categoria;
    @Column(name = "prioridad", nullable = false)
    private String prioridad;
    @Column(name = "fecha_programada", nullable = false)
    private LocalDate fechaProgramada;
    @Column(name = "hora_inicio")
    private LocalTime horaInicio;
    @Column(name = "hora_fin")
    private LocalTime horaFin;
    @Column(name = "ubicacion", length = 100)
    private String ubicacion;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "potrero_id", nullable = true)
    private Potrero potrero;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_id", nullable = true)
    private Lote lote;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsable_id", nullable = true)
    private Usuario responsable;
    @Column(name = "estado", nullable = false)
    private String estado;
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "fecha_completada")
    private LocalDateTime fechaCompletada;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
