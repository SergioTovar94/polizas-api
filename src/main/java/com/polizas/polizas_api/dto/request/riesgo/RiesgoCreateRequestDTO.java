package com.polizas.polizas_api.dto.request.riesgo;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class RiesgoCreateRequestDTO {

    @NotNull(message = "El ID de la póliza es obligatorio")
    private UUID polizaId;

    @NotNull(message = "El ID del tipo de riesgo es obligatorio")
    private UUID tipoRiesgoId;

}
