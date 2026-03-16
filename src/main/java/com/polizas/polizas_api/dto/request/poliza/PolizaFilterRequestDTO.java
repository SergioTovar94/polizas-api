package com.polizas.polizas_api.dto.request.poliza;

import com.polizas.polizas_api.entity.EstadoPoliza;
import com.polizas.polizas_api.entity.TipoPoliza;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PolizaFilterRequestDTO {
    private TipoPoliza tipo;
    private EstadoPoliza estado;
}
