package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "solicitudes_servicio")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SolicitudServicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "finca_id", nullable = false)
    private Finca finca;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "servicio_id", nullable = false)
    private ServicioCatalogo servicio;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_id", nullable = true)
    private Lote lote;
    @Column(name = "prioridad", nullable = false)
    private String prioridad;
    @Column(name = "fecha_solicitada", nullable = false)
    private LocalDate fechaSolicitada;
    @Column(name = "franja_horaria", nullable = false, length = 50)
    private String franjaHoraria;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profesional_asignado_id", nullable = true)
    private Usuario profesionalAsignado;
    @Column(name = "estado_solicitud", nullable = false)
    private String estadoSolicitud;
    @Column(name = "notas", columnDefinition = "TEXT")
    private String notas;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
