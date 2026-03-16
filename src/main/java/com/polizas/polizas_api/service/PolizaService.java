package com.polizas.polizas_api.service;

import java.util.stream.Collectors;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.polizas.polizas_api.dto.request.poliza.PolizaCreateRequestDTO;
import com.polizas.polizas_api.dto.request.poliza.PolizaFilterRequestDTO;
import com.polizas.polizas_api.dto.response.poliza.PolizaConRiesgosDTO;
import com.polizas.polizas_api.dto.response.poliza.PolizaResponseDTO;
import com.polizas.polizas_api.dto.response.riesgo.RiesgoPolizaResponseDTO;
import com.polizas.polizas_api.entity.EstadoPoliza;
import com.polizas.polizas_api.entity.EstadoRiesgo;
import com.polizas.polizas_api.entity.Poliza;
import com.polizas.polizas_api.entity.Riesgo;
import com.polizas.polizas_api.repository.PolizaRepository;
import com.polizas.polizas_api.repository.RiesgoRepository;

@Service
public class PolizaService {

    private final PolizaRepository polizaRepository;
    private final RiesgoRepository riesgoRepository;

    public PolizaService(PolizaRepository polizaRepository, RiesgoRepository riesgoRepository) {
        this.polizaRepository = polizaRepository;
        this.riesgoRepository = riesgoRepository;
    }

    @Transactional
    public Poliza crearPoliza(PolizaCreateRequestDTO request) {

        Poliza poliza = new Poliza();

        poliza.setNumeroPoliza(request.getNumeroPoliza());
        poliza.setTipo(request.getTipo());
        poliza.setFechaInicio(request.getFechaInicio());
        poliza.setMesesVigencia(request.getMesesVigencia());
        poliza.setCanonMensual(request.getCanonMensual());

        poliza.setEstado(EstadoPoliza.NUEVA);
        poliza.setPrima(poliza.getCanonMensual().multiply(BigDecimal.valueOf(poliza.getMesesVigencia())));
        poliza.setFechaFin(poliza.getFechaInicio().plusMonths(poliza.getMesesVigencia()));

        poliza.setFechaCreacion(LocalDateTime.now());

        return polizaRepository.save(poliza);
    }

    @Transactional(readOnly = true)
    public List<PolizaResponseDTO> listarPolizas(PolizaFilterRequestDTO filtros) {
        List<Poliza> polizas;
        if (filtros.getEstado() != null && filtros.getTipo() != null) {
            polizas = polizaRepository.findByTipoAndEstado(
                    filtros.getTipo(),
                    filtros.getEstado());
        } else if (filtros.getEstado() != null) {
            polizas = polizaRepository.findByEstado(filtros.getEstado());
        } else if (filtros.getTipo() != null) {
            polizas = polizaRepository.findByTipo(filtros.getTipo());
        } else {
            polizas = polizaRepository.findAll();
        }

        return polizas.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PolizaConRiesgosDTO obtenerPolizaConRiesgos(UUID polizaId) {
        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new NoSuchElementException("Póliza no encontrada"));

        List<RiesgoPolizaResponseDTO> riesgos = riesgoRepository.findByPolizaId(polizaId)
                .stream().map(r -> new RiesgoPolizaResponseDTO(r))
                .toList();

        return new PolizaConRiesgosDTO(
                poliza.getId(),
                poliza.getNumeroPoliza(),
                poliza.getTipo(),
                poliza.getEstado(),
                riesgos);
    }

    @Transactional
    public PolizaResponseDTO renovarPoliza(UUID id, BigDecimal ipc) {
        BigDecimal nuevo = BigDecimal.valueOf(1).add(ipc);
        Poliza poliza = polizaRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Póliza no encontrada"));

        poliza.setCanonMensual(poliza.getCanonMensual().multiply(nuevo));
        if (poliza.getEstado() == EstadoPoliza.CANCELADA) {
            throw new IllegalStateException("No se puede renovar una póliza cancelada");
        }
        poliza.setEstado(EstadoPoliza.RENOVADA);
        poliza.setPrima(poliza.getPrima().multiply(nuevo));
        poliza.setFechaFin(poliza.getFechaInicio().plusMonths(poliza.getMesesVigencia()));

        poliza.setFechaCreacion(LocalDateTime.now());
        Poliza polizaGuardada = polizaRepository.save(poliza);
        return convertToDTO(polizaGuardada);
    }

    @Transactional
    public PolizaResponseDTO cancelarPoliza(UUID id) {
        Poliza poliza = polizaRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Póliza no encontrada"));

        poliza.setEstado(EstadoPoliza.CANCELADA);

        List<Riesgo> riesgos = riesgoRepository.findByPolizaId(poliza.getId());

        for (Riesgo riesgo : riesgos) {
            riesgo.setEstado(EstadoRiesgo.CANCELADO);
        }

        riesgoRepository.saveAll(riesgos);

        Poliza polizaGuardada = polizaRepository.save(poliza);
        return convertToDTO(polizaGuardada);
    }

    private PolizaResponseDTO convertToDTO(Poliza poliza) {

        PolizaResponseDTO dto = new PolizaResponseDTO();
        dto.setId(poliza.getId());
        dto.setNumeroPoliza(poliza.getNumeroPoliza());
        dto.setTipo(poliza.getTipo());
        dto.setEstado(poliza.getEstado());
        dto.setFechaInicio(poliza.getFechaInicio());
        dto.setFechaFin(poliza.getFechaFin());
        dto.setMesesVigencia(poliza.getMesesVigencia());
        dto.setCanonMensual(poliza.getCanonMensual());
        dto.setPrima(poliza.getPrima());
        dto.setFechaCreacion(poliza.getFechaCreacion());
        dto.setFechaRenovacion(poliza.getFechaRenovacion());

        return dto;

    }

}
