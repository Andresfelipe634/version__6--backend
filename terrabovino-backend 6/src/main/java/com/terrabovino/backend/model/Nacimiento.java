package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "nacimientos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Nacimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parto_id", nullable = false)
    private Parto parto;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cria_bovino_id", nullable = false)
    private Bovino criaBovino;
    @Column(name = "sexo_cria", nullable = false)
    private String sexoCria;
    @Column(name = "peso_nacimiento_kg", nullable = false)
    private BigDecimal pesoNacimientoKg;
    @Column(name = "vigor_cria", nullable = false, length = 50)
    private String vigorCria;
    @Column(name = "estado_cria", nullable = false)
    private String estadoCria;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
