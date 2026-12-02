package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "gestaciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Gestacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hembra_id", nullable = false)
    private Bovino hembra;
    @Column(name = "fecha_confirmacion", nullable = false)
    private LocalDate fechaConfirmacion;
    @Column(name = "metodo_diagnostico", nullable = false)
    private String metodoDiagnostico;
    @Column(name = "dias_gestacion_estimados", nullable = false)
    private Integer diasGestacionEstimados;
    @Column(name = "fecha_probable_parto", nullable = false)
    private LocalDate fechaProbableParto;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "veterinario_id", nullable = true)
    private Usuario veterinario;
    @Column(name = "estado_gestacion", nullable = false)
    private String estadoGestacion;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
