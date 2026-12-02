package com.terrabovino.backend.dto.response;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
public class PotreroResponseDTO {
    private Long id;
    private Long fincaId;
    private String fincaNombre;
    private String nombre;
    private String codigoPotrero;
    private BigDecimal areaHectareas;
    private String tipoPasto;
    private Integer capacidadBovinos;
    private String estado;
    private String observaciones;
}
