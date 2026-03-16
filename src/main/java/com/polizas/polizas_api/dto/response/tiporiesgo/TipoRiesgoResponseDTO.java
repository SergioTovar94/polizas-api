package com.polizas.polizas_api.dto.response.tiporiesgo;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
public class TipoRiesgoResponseDTO {

    private UUID id;

    @NotNull(message = "El nombre del tipo de riesgo es obligatorio")
    private String nombre;

    private String descripcion;

}
