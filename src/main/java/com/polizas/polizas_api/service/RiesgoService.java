package com.polizas.polizas_api.service;

import com.polizas.polizas_api.dto.request.riesgo.RiesgoCreateRequestDTO;
import com.polizas.polizas_api.entity.EstadoRiesgo;
import com.polizas.polizas_api.entity.Poliza;
import com.polizas.polizas_api.entity.Riesgo;
import com.polizas.polizas_api.entity.TipoRiesgo;
import com.polizas.polizas_api.repository.PolizaRepository;
import com.polizas.polizas_api.repository.RiesgoRepository;
import com.polizas.polizas_api.repository.TipoRiesgoRepository;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RiesgoService {

    private RiesgoRepository riesgoRepository;
    private final PolizaRepository polizaRepository;
    private final TipoRiesgoRepository tipoRiesgoRepository;

    public RiesgoService(RiesgoRepository riesgoRepository, PolizaRepository polizaRepository,
            TipoRiesgoRepository tipoRiesgoRepository) {
        this.riesgoRepository = riesgoRepository;
        this.polizaRepository = polizaRepository;
        this.tipoRiesgoRepository = tipoRiesgoRepository;
    }

    @Transactional
    public Riesgo crearRiesgo(RiesgoCreateRequestDTO request) {
        Riesgo riesgo = new Riesgo();
        Poliza poliza = polizaRepository.findById(request.getPolizaId())
                .orElseThrow(() -> new IllegalArgumentException("Póliza no encontrada"));
        riesgo.setPoliza(poliza);
        TipoRiesgo tipoRiesgo = tipoRiesgoRepository.findById(request.getTipoRiesgoId())
                .orElseThrow(() -> new IllegalArgumentException("Tipo de riesgo no encontrado"));
        riesgo.setTipoRiesgo(tipoRiesgo);
        riesgo.setEstado(EstadoRiesgo.ACTIVO);
        riesgo.setFechaAsociacion(LocalDateTime.now());
        return riesgoRepository.save(riesgo);
    }

}
