package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "auditoria_sistema")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditoriaSistema {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = true)
    private Usuario usuario;
    @Column(name = "fecha_hora", nullable = false)
    private LocalDateTime fechaHora;
    @Column(name = "evento", nullable = false, length = 100)
    private String evento;
    @Column(name = "modulo", nullable = false, length = 50)
    private String modulo;
    @Column(name = "origen_ip", length = 45)
    private String origenIp;
    @Column(name = "detalles", columnDefinition = "TEXT")
    private String detalles;
}
