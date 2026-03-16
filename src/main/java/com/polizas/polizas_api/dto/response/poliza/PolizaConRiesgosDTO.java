package com.polizas.polizas_api.dto.response.poliza;

import com.polizas.polizas_api.dto.response.riesgo.RiesgoPolizaResponseDTO;
import com.polizas.polizas_api.entity.EstadoPoliza;
import com.polizas.polizas_api.entity.TipoPoliza;

import java.util.UUID;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PolizaConRiesgosDTO {
    private UUID id;
    private String numeroPoliza;
    private TipoPoliza tipo;
    private EstadoPoliza estado;
    private List<RiesgoPolizaResponseDTO> riesgos;

}
