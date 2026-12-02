package com.terrabovino.backend.dto.response;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class ProduccionLecheResponseDTO {
    private Long id;
    private Long bovinoId;
    private String bovinoArete;
    private LocalDate fechaOrdeno;
    private BigDecimal litrosManana;
    private BigDecimal litrosTarde;
    private BigDecimal litrosTotal;
    private BigDecimal grasaPorcentaje;
    private BigDecimal proteinaPorcentaje;
    private Integer conteoCelulasSomaticas;
}
