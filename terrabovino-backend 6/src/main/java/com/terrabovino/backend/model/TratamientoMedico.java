package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "tratamientos_medicos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TratamientoMedico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "diagnostico", nullable = false, length = 150)
    private String diagnostico;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "insumo_medicamento_id", nullable = true)
    private Insumo insumoMedicamento;
    @Column(name = "dosis", nullable = false, length = 50)
    private String dosis;
    @Column(name = "duracion_dias", nullable = false)
    private Integer duracionDias;
    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;
    @Column(name = "dias_retiro_leche", nullable = false)
    private Integer diasRetiroLeche;
    @Column(name = "dias_retiro_carne", nullable = false)
    private Integer diasRetiroCarne;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "veterinario_id", nullable = true)
    private Usuario veterinario;
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
