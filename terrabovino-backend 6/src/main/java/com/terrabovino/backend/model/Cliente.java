package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "clientes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "nombre_razon_social", nullable = false, length = 150)
    private String nombreRazonSocial;
    @Column(name = "nit_cedula", nullable = false, unique = true, length = 30)
    private String nitCedula;
    @Column(name = "telefono", length = 20)
    private String telefono;
    @Column(name = "correo", length = 100)
    private String correo;
    @Column(name = "direccion", length = 150)
    private String direccion;
    @Column(name = "municipio", nullable = false, length = 100)
    private String municipio;
    @Column(name = "tipo_cliente", nullable = false)
    private String tipoCliente;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
