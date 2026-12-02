package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "proveedores")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "nombre_empresa", nullable = false, length = 150)
    private String nombreEmpresa;
    @Column(name = "nit_cedula", nullable = false, unique = true, length = 30)
    private String nitCedula;
    @Column(name = "contacto_principal", nullable = false, length = 100)
    private String contactoPrincipal;
    @Column(name = "telefono", nullable = false, length = 20)
    private String telefono;
    @Column(name = "correo", length = 100)
    private String correo;
    @Column(name = "direccion", length = 150)
    private String direccion;
    @Column(name = "tipo_insumos_servicios", nullable = false, length = 100)
    private String tipoInsumosServicios;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
