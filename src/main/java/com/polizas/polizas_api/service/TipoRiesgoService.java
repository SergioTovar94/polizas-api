package com.polizas.polizas_api.service;

import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.polizas.polizas_api.dto.request.tiporiesgo.TipoRiesgoCreateRequestDTO;
import com.polizas.polizas_api.dto.response.tiporiesgo.TipoRiesgoResponseDTO;
import com.polizas.polizas_api.entity.TipoRiesgo;
import com.polizas.polizas_api.repository.TipoRiesgoRepository;
import java.util.List;

import org.springframework.transaction.annotation.Transactional;

@Service
public class TipoRiesgoService {

    private final TipoRiesgoRepository tipoRiesgoRepository;

    public TipoRiesgoService(TipoRiesgoRepository tipoRiesgoRepository) {
        this.tipoRiesgoRepository = tipoRiesgoRepository;
    }

    @Transactional
    public TipoRiesgo crearTipoRiesgo(TipoRiesgoCreateRequestDTO request) {
        TipoRiesgo tipoRiesgo = new TipoRiesgo();
        tipoRiesgo.setNombre(request.getNombre());

        if (request.getDescripcion() != null) {
            tipoRiesgo.setDescripcion(request.getDescripcion());
        }
        return tipoRiesgoRepository.save(tipoRiesgo);
    }

    @Transactional(readOnly = true)
    public List<TipoRiesgoResponseDTO> listarTiposRiesgo() {
        List<TipoRiesgo> riesgos;
        riesgos = tipoRiesgoRepository.findAll();

        return riesgos.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private TipoRiesgoResponseDTO convertToDTO(TipoRiesgo tipoRiesgo) {
        TipoRiesgoResponseDTO dto = new TipoRiesgoResponseDTO();
        dto.setId(tipoRiesgo.getId());
        dto.setNombre(tipoRiesgo.getNombre());
        dto.setDescripcion(tipoRiesgo.getDescripcion());
        return dto;
    }

}
