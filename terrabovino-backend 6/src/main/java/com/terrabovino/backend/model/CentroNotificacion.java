package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "centro_notificaciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CentroNotificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;
    @Column(name = "titulo", nullable = false, length = 100)
    private String titulo;
    @Column(name = "mensaje", nullable = false, columnDefinition = "TEXT")
    private String mensaje;
    @Column(name = "tipo_alerta", nullable = false)
    private String tipoAlerta;
    @Column(name = "leida", nullable = false)
    private Boolean leida;
    @Column(name = "fecha_envio", nullable = false)
    private LocalDateTime fechaEnvio;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
