package com.polizas.polizas_api.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.polizas.polizas_api.dto.request.tiporiesgo.TipoRiesgoCreateRequestDTO;
import com.polizas.polizas_api.dto.response.tiporiesgo.TipoRiesgoResponseDTO;
import com.polizas.polizas_api.entity.TipoRiesgo;
import com.polizas.polizas_api.service.TipoRiesgoService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@RestController
@RequestMapping("/tipos-riesgo")
public class TipoRiesgoController {

    private final TipoRiesgoService tipoRiesgoService;

    public TipoRiesgoController(TipoRiesgoService tipoRiesgoService) {
        this.tipoRiesgoService = tipoRiesgoService;
    }

    @PostMapping
    public TipoRiesgo crearTipoRiesgo(@Valid @RequestBody TipoRiesgoCreateRequestDTO request) {
        return tipoRiesgoService.crearTipoRiesgo(request);
    }

    @GetMapping
    public ResponseEntity<List<TipoRiesgoResponseDTO>> listarRiesgos() {
        List<TipoRiesgoResponseDTO> tiposRiesgo = tipoRiesgoService.listarTiposRiesgo();
        return ResponseEntity.ok(tiposRiesgo);
    }

}
