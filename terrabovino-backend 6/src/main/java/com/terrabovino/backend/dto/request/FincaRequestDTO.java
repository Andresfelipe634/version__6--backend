package com.terrabovino.backend.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class FincaRequestDTO {
    @NotBlank(message = "El nombre de la finca es obligatorio")
    private String nombre;

    @NotBlank(message = "El municipio es obligatorio")
    private String municipio;

    @NotNull(message = "El área en hectáreas es obligatoria")
    @Positive(message = "El área debe ser un número positivo")
    private BigDecimal areaHectareas;

    @NotBlank(message = "El propósito es obligatorio")
    private String proposito;

    @NotBlank(message = "El responsable es obligatorio")
    private String responsable;

    private String estado;
}
