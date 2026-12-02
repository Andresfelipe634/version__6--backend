package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "permisos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Permiso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "modulo", nullable = false, length = 50)
    private String modulo;
    @Column(name = "clave", nullable = false, unique = true, length = 50)
    private String clave;
    @Column(name = "accion", nullable = false, length = 50)
    private String accion;
    @Column(name = "descripcion", length = 255)
    private String descripcion;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
