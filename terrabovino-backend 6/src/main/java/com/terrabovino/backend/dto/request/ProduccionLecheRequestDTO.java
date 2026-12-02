package com.terrabovino.backend.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ProduccionLecheRequestDTO {
    @NotNull(message = "El ID del bovino es obligatorio")
    private Long bovinoId;

    @NotNull(message = "La fecha de ordeño es obligatoria")
    private LocalDate fechaOrdeno;

    @NotNull(message = "Los litros de la mañana son obligatorios")
    @PositiveOrZero
    private BigDecimal litrosManana;

    @NotNull(message = "Los litros de la tarde son obligatorios")
    @PositiveOrZero
    private BigDecimal litrosTarde;

    private BigDecimal litrosTotal;
    private BigDecimal grasaPorcentaje;
    private BigDecimal proteinaPorcentaje;
    private Integer conteoCelulasSomaticas;
    private Long responsableId;
}
