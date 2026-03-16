package com.polizas.polizas_api.repository;

import com.polizas.polizas_api.entity.EstadoPoliza;
import com.polizas.polizas_api.entity.Poliza;
import com.polizas.polizas_api.entity.TipoPoliza;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PolizaRepository extends JpaRepository<Poliza, UUID> {
    List<Poliza> findByTipo(TipoPoliza tipo);

    List<Poliza> findByEstado(EstadoPoliza estado);

    List<Poliza> findByTipoAndEstado(TipoPoliza tipo, EstadoPoliza estado);

}
