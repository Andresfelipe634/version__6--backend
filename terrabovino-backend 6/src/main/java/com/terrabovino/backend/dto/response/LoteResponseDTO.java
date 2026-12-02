package com.terrabovino.backend.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoteResponseDTO {
    private Long id;
    private Long fincaId;
    private String fincaNombre;
    private String nombre;
    private String codigoLote;
    private String categoria;
    private String observaciones;
}
