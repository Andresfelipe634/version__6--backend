package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "gestion_documentos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GestionDocumento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "finca_id", nullable = false)
    private Finca finca;
    @Column(name = "titulo_documento", nullable = false, length = 100)
    private String tituloDocumento;
    @Column(name = "categoria", nullable = false, length = 50)
    private String categoria;
    @Column(name = "archivo_url", nullable = false, length = 255)
    private String archivoUrl;
    @Column(name = "fecha_carga", nullable = false)
    private LocalDateTime fechaCarga;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subido_por_id", nullable = true)
    private Usuario subidoPor;
}
