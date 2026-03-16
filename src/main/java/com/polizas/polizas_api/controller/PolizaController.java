package com.polizas.polizas_api.controller;

import org.springframework.web.bind.annotation.RestController;

import com.polizas.polizas_api.dto.request.poliza.PolizaCreateRequestDTO;
import com.polizas.polizas_api.dto.request.poliza.PolizaFilterRequestDTO;
import com.polizas.polizas_api.dto.response.poliza.PolizaConRiesgosDTO;
import com.polizas.polizas_api.dto.response.poliza.PolizaResponseDTO;
import com.polizas.polizas_api.dto.response.poliza.RenovacionRequestDTO;
import com.polizas.polizas_api.entity.EstadoPoliza;
import com.polizas.polizas_api.entity.Poliza;
import com.polizas.polizas_api.entity.TipoPoliza;
import com.polizas.polizas_api.service.PolizaService;

import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/polizas")
public class PolizaController {

    private final PolizaService polizaService;

    public PolizaController(PolizaService polizaService) {
        this.polizaService = polizaService;
    }

    @PostMapping
    public PolizaResponseDTO crearPoliza(@Valid @RequestBody PolizaCreateRequestDTO request) {
        Poliza polizaCreada = polizaService.crearPoliza(request);
        return new PolizaResponseDTO(polizaCreada);
    }

    @GetMapping
    public ResponseEntity<List<PolizaResponseDTO>> listarPolizas(
            @RequestParam(required = false) TipoPoliza tipo,
            @RequestParam(required = false) EstadoPoliza estado) {

        PolizaFilterRequestDTO filtros = new PolizaFilterRequestDTO();
        filtros.setEstado(estado);
        filtros.setTipo(tipo);
        List<PolizaResponseDTO> polizas = polizaService.listarPolizas(filtros);
        return ResponseEntity.ok(polizas);
    }

    @GetMapping("/{id}/riesgos")
    public ResponseEntity<PolizaConRiesgosDTO> getRiesgosPorPoliza(@PathVariable UUID id) {

        PolizaConRiesgosDTO poliza = polizaService.obtenerPolizaConRiesgos(id);

        return ResponseEntity.ok(poliza);
    }

    @PostMapping("/{id}/renovar")
    public ResponseEntity<PolizaResponseDTO> renovarPoliza(
            @PathVariable UUID id,
            @RequestBody RenovacionRequestDTO request) {

        PolizaResponseDTO poliza = polizaService.renovarPoliza(id, request.getIpc());
        return ResponseEntity.ok(poliza);
    }

    @PostMapping("/{id}/cancelar")
    public ResponseEntity<PolizaResponseDTO> cancelarPoliza(
            @PathVariable UUID id) {

        PolizaResponseDTO poliza = polizaService.cancelarPoliza(id);
        return ResponseEntity.ok(poliza);
    }
}
