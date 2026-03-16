package com.polizas.polizas_api.dto.request.poliza;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.polizas.polizas_api.entity.TipoPoliza;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PolizaCreateRequestDTO {

    @NotNull(message = "El número de póliza es obligatorio")
    private String numeroPoliza;

    @NotNull(message = "El tipo de póliza es obligatorio")
    private TipoPoliza tipo;

    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate fechaInicio;

    @NotNull(message = "Los meses de vigencia son obligatorios")
    private Integer mesesVigencia;

    @NotNull(message = "El canon mensual es obligatorio")
    private BigDecimal canonMensual;

}
