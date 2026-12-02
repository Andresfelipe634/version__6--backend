package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "bovinos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bovino {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "finca_id", nullable = false)
    private Finca finca;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_id", nullable = true)
    private Lote lote;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "potrero_id", nullable = true)
    private Potrero potrero;
    @Column(name = "numero_arete", nullable = false, unique = true, length = 30)
    private String numeroArete;
    @Column(name = "nombre", length = 50)
    private String nombre;
    @Column(name = "sexo", nullable = false)
    private String sexo;
    @Column(name = "raza", nullable = false, length = 50)
    private String raza;
    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;
    @Column(name = "peso_nacimiento_kg")
    private BigDecimal pesoNacimientoKg;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "padre_id", nullable = true)
    private Bovino padre;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "madre_id", nullable = true)
    private Bovino madre;
    @Column(name = "proposito", nullable = false, length = 50)
    private String proposito;
    @Column(name = "estado_salud", nullable = false, length = 30)
    private String estadoSalud;
    @Column(name = "estado_productivo", nullable = false, length = 30)
    private String estadoProductivo;
    @Column(name = "foto_url", length = 255)
    private String fotoUrl;
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
