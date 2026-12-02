package com.terrabovino.backend.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Data
@Builder
public class ActividadResponseDTO {
    private Long id;
    private Long fincaId;
    private String fincaNombre;
    private String codigoIdentificador;
    private String titulo;
    private String categoria;
    private String prioridad;
    private LocalDate fechaProgramada;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private String ubicacion;
    private String estado;
    private String observaciones;
    private LocalDateTime fechaCompletada;
}
