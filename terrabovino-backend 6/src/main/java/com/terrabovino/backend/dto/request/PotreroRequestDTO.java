package com.terrabovino.backend.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class PotreroRequestDTO {
    @NotNull(message = "El ID de la finca es obligatorio")
    private Long fincaId;

    @NotBlank(message = "El nombre del potrero es obligatorio")
    private String nombre;

    @NotBlank(message = "El código de potrero es obligatorio")
    private String codigoPotrero;

    @NotNull(message = "El área en hectáreas es obligatoria")
    @Positive
    private BigDecimal areaHectareas;

    @NotBlank(message = "El tipo de pasto es obligatorio")
    private String tipoPasto;

    @NotNull
    @Positive
    private Integer capacidadBovinos;

    private String estado;
    private String observaciones;
}
