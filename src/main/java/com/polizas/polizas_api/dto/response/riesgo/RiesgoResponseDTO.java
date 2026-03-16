package com.polizas.polizas_api.dto.response.riesgo;

import java.time.LocalDateTime;
import java.util.UUID;

import com.polizas.polizas_api.entity.Poliza;
import com.polizas.polizas_api.entity.Riesgo;
import com.polizas.polizas_api.entity.TipoRiesgo;

import lombok.Data;

@Data
public class RiesgoResponseDTO {

    private UUID id;
    private TipoRiesgo tipoRiesgo;
    private Poliza poliza;
    private LocalDateTime fechaAsociacion;

    public RiesgoResponseDTO(Riesgo riesgo) {
        this.id = riesgo.getId();
        this.poliza = riesgo.getPoliza();
        this.tipoRiesgo = riesgo.getTipoRiesgo();
        this.fechaAsociacion = riesgo.getFechaAsociacion();
    }

}
