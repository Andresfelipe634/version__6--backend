package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "roles_permisos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RolPermiso {

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "rol_id", nullable = false)
    private Rol rol;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "permiso_id", nullable = false)
    private Permiso permiso;
    @Column(name = "consultar", nullable = false)
    private Boolean consultar;
    @Column(name = "registrar", nullable = false)
    private Boolean registrar;
    @Column(name = "editar", nullable = false)
    private Boolean editar;
    @Column(name = "aprobar_exportar", nullable = false)
    private Boolean aprobarExportar;
}
