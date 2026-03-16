package com.polizas.polizas_api.dto.response.riesgo;

import java.time.LocalDateTime;
import java.util.UUID;

import com.polizas.polizas_api.entity.EstadoRiesgo;
import com.polizas.polizas_api.entity.Riesgo;

import lombok.Data;

@Data
public class RiesgoPolizaResponseDTO {

    private UUID id;
    private String tipoRiesgo;
    private EstadoRiesgo estado;
    private LocalDateTime fechaAsociacion;

    public RiesgoPolizaResponseDTO(Riesgo riesgo) {
        this.id = riesgo.getId();
        this.tipoRiesgo = riesgo.getTipoRiesgo().getNombre();
        this.estado = riesgo.getEstado();
        this.fechaAsociacion = riesgo.getFechaAsociacion();
    }

}
