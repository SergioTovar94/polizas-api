package com.polizas.polizas_api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.polizas.polizas_api.dto.request.riesgo.RiesgoCreateRequestDTO;
import com.polizas.polizas_api.dto.response.riesgo.RiesgoResponseDTO;
import com.polizas.polizas_api.entity.Riesgo;
import com.polizas.polizas_api.service.RiesgoService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RequestMapping("/riesgos")
@RestController
public class RiesgoController {

    private final RiesgoService riesgoService;

    public RiesgoController(RiesgoService riesgoService) {
        this.riesgoService = riesgoService;
    }

    @PostMapping
    public RiesgoResponseDTO crearRiesgo(@Valid @RequestBody RiesgoCreateRequestDTO request) {
        Riesgo riesgoCreado = riesgoService.crearRiesgo(request);

        return new RiesgoResponseDTO(riesgoCreado);
    }

}
