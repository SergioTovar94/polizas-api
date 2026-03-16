package com.polizas.polizas_api.dto.request.tiporiesgo;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TipoRiesgoCreateRequestDTO {

    @NotNull(message = "El nombre del tipo de riesgo es obligatorio")
    private String nombre;

    private String descripcion;

}
