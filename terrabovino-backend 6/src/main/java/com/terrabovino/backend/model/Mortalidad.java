package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "mortalidad")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Mortalidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "fecha_muerte", nullable = false)
    private LocalDate fechaMuerte;
    @Column(name = "causa_principal", nullable = false, length = 100)
    private String causaPrincipal;
    @Column(name = "diagnostico_veterinario", columnDefinition = "TEXT")
    private String diagnosticoVeterinario;
    @Column(name = "acta_disposicion_url", length = 255)
    private String actaDisposicionUrl;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsable_id", nullable = true)
    private Usuario responsable;
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
