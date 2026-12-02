package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "copias_seguridad")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CopiaSeguridad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "nombre_archivo", nullable = false, length = 150)
    private String nombreArchivo;
    @Column(name = "tamano_mb", nullable = false)
    private BigDecimal tamanoMb;
    @Column(name = "fecha_generacion", nullable = false)
    private LocalDateTime fechaGeneracion;
    @Column(name = "tipo_copia", nullable = false)
    private String tipoCopia;
    @Column(name = "estado", nullable = false)
    private String estado;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
