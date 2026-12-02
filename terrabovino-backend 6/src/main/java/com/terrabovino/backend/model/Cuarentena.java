package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "cuarentena")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cuarentena {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "fecha_ingreso", nullable = false)
    private LocalDate fechaIngreso;
    @Column(name = "fecha_salida_prevista", nullable = false)
    private LocalDate fechaSalidaPrevista;
    @Column(name = "fecha_salida_real")
    private LocalDate fechaSalidaReal;
    @Column(name = "motivo_cuarentena", nullable = false, length = 150)
    private String motivoCuarentena;
    @Column(name = "estado_sanitario", nullable = false, length = 50)
    private String estadoSanitario;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsable_id", nullable = true)
    private Usuario responsable;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
