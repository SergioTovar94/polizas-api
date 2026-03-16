package com.polizas.polizas_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.polizas.polizas_api.dto.request.EventoCoreRequestDTO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/core-mock")
public class CoreMockController {

    private static final Logger log = LoggerFactory.getLogger(CoreMockController.class);

    @PostMapping("/evento")
    public ResponseEntity<String> recibirEvento(
            @RequestHeader(value = "x-api-key", required = false) String apiKey,
            @RequestBody EventoCoreRequestDTO request) {

        if (!"123456".equals(apiKey)) {
            return ResponseEntity
                    .status(401)
                    .body("API Key inválida");
        }

        log.info("Evento enviado al CORE -> Evento: {}, PolizaId: {}",
                request.getEvento(),
                request.getPolizaId());

        return ResponseEntity.ok("Evento recibido por CORE mock");
    }
}
