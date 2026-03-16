package com.polizas.polizas_api.dto.response.poliza;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import com.polizas.polizas_api.entity.EstadoPoliza;
import com.polizas.polizas_api.entity.Poliza;
import com.polizas.polizas_api.entity.TipoPoliza;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PolizaResponseDTO {

    private UUID id;
    private String numeroPoliza;
    private TipoPoliza tipo;
    private EstadoPoliza estado;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Integer mesesVigencia;
    private BigDecimal canonMensual;
    private BigDecimal prima;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaRenovacion;

    public PolizaResponseDTO(Poliza poliza) {
        this.id = poliza.getId();
        this.numeroPoliza = poliza.getNumeroPoliza();
        this.tipo = poliza.getTipo();
        this.estado = poliza.getEstado();
        this.fechaInicio = poliza.getFechaInicio();
        this.fechaFin = poliza.getFechaFin();
        this.mesesVigencia = poliza.getMesesVigencia();
        this.canonMensual = poliza.getCanonMensual();
        this.prima = poliza.getPrima();
        this.fechaCreacion = poliza.getFechaCreacion();
        this.fechaRenovacion = poliza.getFechaRenovacion();
    }

}
