package com.polizas.polizas_api.config;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.polizas.polizas_api.entity.EstadoPoliza;
import com.polizas.polizas_api.entity.EstadoRiesgo;
import com.polizas.polizas_api.entity.Poliza;
import com.polizas.polizas_api.entity.Riesgo;
import com.polizas.polizas_api.entity.TipoPoliza;
import com.polizas.polizas_api.entity.TipoRiesgo;
import com.polizas.polizas_api.repository.PolizaRepository;
import com.polizas.polizas_api.repository.RiesgoRepository;
import com.polizas.polizas_api.repository.TipoRiesgoRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final PolizaRepository polizaRepository;
    private final RiesgoRepository riesgoRepository;
    private final TipoRiesgoRepository tipoRiesgoRepository;

    @Override
    public void run(String... args) throws Exception {
        // Crear tipos de riesgo
        TipoRiesgo incendio = new TipoRiesgo();
        incendio.setNombre("Incendio");
        incendio.setDescripcion("Daño por incendio");
        tipoRiesgoRepository.save(incendio);

        TipoRiesgo robo = new TipoRiesgo();
        robo.setNombre("Robo");
        robo.setDescripcion("Daño por robo");
        tipoRiesgoRepository.save(robo);

        // Crear pólizas
        Poliza poliza1 = new Poliza();
        poliza1.setNumeroPoliza("POL-001");
        poliza1.setTipo(TipoPoliza.INDIVIDUAL);
        poliza1.setEstado(EstadoPoliza.NUEVA);
        poliza1.setFechaInicio(LocalDate.now());
        poliza1.setMesesVigencia(12);
        poliza1.setFechaFin(poliza1.getFechaInicio().plusMonths(poliza1.getMesesVigencia()));
        poliza1.setCanonMensual(BigDecimal.valueOf(500_000));
        poliza1.setPrima(poliza1.getCanonMensual().multiply(BigDecimal.valueOf(poliza1.getMesesVigencia())));
        poliza1.setFechaCreacion(LocalDateTime.now());
        polizaRepository.save(poliza1);

        Poliza poliza2 = new Poliza();
        poliza2.setNumeroPoliza("POL-002");
        poliza2.setTipo(TipoPoliza.COLECTIVA);
        poliza2.setEstado(EstadoPoliza.NUEVA);
        poliza2.setFechaInicio(LocalDate.now());
        poliza2.setMesesVigencia(24);
        poliza2.setFechaFin(poliza2.getFechaInicio().plusMonths(poliza2.getMesesVigencia()));
        poliza2.setCanonMensual(BigDecimal.valueOf(300_000));
        poliza2.setPrima(poliza2.getCanonMensual().multiply(BigDecimal.valueOf(poliza2.getMesesVigencia())));
        poliza2.setFechaCreacion(LocalDateTime.now());
        polizaRepository.save(poliza2);

        // Crear riesgos asociados a las pólizas
        Riesgo riesgo1 = new Riesgo();
        riesgo1.setPoliza(poliza1);
        riesgo1.setTipoRiesgo(incendio);
        riesgo1.setEstado(EstadoRiesgo.ACTIVO);
        riesgo1.setFechaAsociacion(LocalDateTime.now());
        riesgoRepository.save(riesgo1);

        Riesgo riesgo2 = new Riesgo();
        riesgo2.setPoliza(poliza1);
        riesgo2.setTipoRiesgo(robo);
        riesgo2.setEstado(EstadoRiesgo.ACTIVO);
        riesgo2.setFechaAsociacion(LocalDateTime.now());
        riesgoRepository.save(riesgo2);

        System.out.println("Datos iniciales cargados correctamente!");
    }
}