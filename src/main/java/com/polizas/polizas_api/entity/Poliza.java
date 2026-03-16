package com.polizas.polizas_api.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "polizas")
public class Poliza {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "numero_poliza", unique = true, nullable = false)
    private String numeroPoliza;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_poliza", nullable = false)
    private TipoPoliza tipo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoPoliza estado;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin", nullable = false)
    private LocalDate fechaFin;

    @Column(name = "meses_vigencia", nullable = false)
    private Integer mesesVigencia;

    @Column(name = "canon_mensual", nullable = false)
    private BigDecimal canonMensual;

    @Column(nullable = false)
    private BigDecimal prima;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_renovacion")
    private LocalDateTime fechaRenovacion;

}
