package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "sesiones_activas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SesionActiva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;
    @Column(name = "ip_origen", nullable = false, length = 45)
    private String ipOrigen;
    @Column(name = "dispositivo_navegador", nullable = false, length = 255)
    private String dispositivoNavegador;
    @Column(name = "fecha_inicio_sesion", nullable = false)
    private LocalDateTime fechaInicioSesion;
    @Column(name = "ultima_actividad", nullable = false)
    private LocalDateTime ultimaActividad;
    @Column(name = "estado_sesion", nullable = false)
    private String estadoSesion;
}
